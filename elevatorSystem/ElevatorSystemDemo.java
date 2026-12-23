

import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Collections;

/*
Functional Requirements:

1. Elevator system should support multiple elevators.
2. Elevator system should support multiple types of
   scheduling algorithms.
3. Elevator system should support both external and
   internal requests.
4. Elevator system should support display on each floor.


---------- OUT OF SCOPE ----------

1. Emergency handling
2. Accessibility sounds


Non-Functional Requirements:

1. Thread-safe
2. Each elevator runs in an independent thread.
3. Extensibility
4. Code should follow SOLID principles.
5. Low waiting time


Core Entities:

1. ElevatorSystem
2. Elevator
3. SchedulingAlgorithm <Interface>
4. Display
5. Direction ENUM
6. ElevatorState ENUM
7. Request
   - Internal Request
   - External Request


Design Notes:

- Each elevator runs in its own independent thread.

- External request:
  A person standing on a floor presses UP or DOWN.

- Internal request:
  A person inside the elevator selects a destination floor.

- UP requests are maintained using a MIN HEAP.

- DOWN requests are maintained using a MAX HEAP.

- SchedulingAlgorithm decides which elevator should
  serve a request.

- Strategy Design Pattern can be used to support
  multiple scheduling algorithms.
*/


public class ElevatorSystemDemo {

    public static void main(String[] args)
            throws InterruptedException {

        SchedulingAlgorithm algorithm =
            new nearestElevator();

        ElevatorSystem system =
            new ElevatorSystem(algorithm);

        system.startElevatorSystem(3);

        system.requestElevator(
            new Request(5, Directions.UP)
        );

        system.requestElevator(
            new Request(8, Directions.UP)
        );

        system.requestElevator(
            new Request(2, Directions.DOWN)
        );

        Thread.sleep(15000);

        system.shutdown();
    }
}


class ElevatorSystem {

    private List<Elevator> elevators = new ArrayList<>();
    private List<Thread> threads = new ArrayList<>();

    private SchedulingAlgorithm schedulingAlgorithm;

    public ElevatorSystem(SchedulingAlgorithm schedulingAlgorithm) {
        this.schedulingAlgorithm = schedulingAlgorithm;
    }

    public void requestElevator(Request request) {

        Elevator elevator =
            schedulingAlgorithm.getElevator(elevators, request);

        elevator.assignRequest(request);
    }

    public void startElevatorSystem(int count) {

        // Thread initialization

        for (int i = 0; i < count; i++) {

            Elevator elevator = new Elevator(i);

            Thread thread = new Thread(elevator);

            elevators.add(elevator);
            threads.add(thread);

            thread.start();
        }
    }

     public void shutdown() {
        for (Thread thread : threads) {
            thread.interrupt();
        }
    }
}


enum ElevatorState {

    MOVING,
    IDLE,
    DOOR_OPEN,
    DOOR_CLOSED
}


enum Directions {

    UP,
    DOWN,
    IDLE
}


class Request {

    int floor;
    Directions direction;

    public Request(int floor, Directions direction) {
        this.floor = floor;
        this.direction = direction;
    }
}


interface SchedulingAlgorithm {

    Elevator getElevator(List<Elevator> elevators, Request request);

}


class nearestElevator implements SchedulingAlgorithm {

    @Override
    public Elevator getElevator(List<Elevator> elevators, Request request) {

        int minDistance = Integer.MAX_VALUE;
        Elevator nearest = null;
        for(Elevator elevator: elevators){
           int distance = Math.abs(
                elevator.getCurrentFloor() - request.floor
            );

            if (distance < minDistance) {
                minDistance = distance;
                nearest = elevator;
            }
        }
        return nearest;

    }
}


class Elevator implements Runnable {

    private int id;

    // MIN HEAP
    private Queue<Integer> upStops =
        new PriorityQueue<>();

    // MAX HEAP
    private Queue<Integer> downStops =
        new PriorityQueue<>(Collections.reverseOrder());

    private boolean isRunning = false;

    private int currentFloor;
    private ElevatorState currentState = ElevatorState.IDLE;

    private Directions currentDirection = Directions.IDLE;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.isRunning = true;
    }


    public synchronized void assignRequest(Request request) {

        if (request.floor >= currentFloor) {
            upStops.offer(request.floor);
        } else {
            downStops.offer(request.floor);
        }

        notifyAll();
    }
    void step(){
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }


    @Override
    public void run() {

        try {
            while (isRunning &&
                !Thread.currentThread().isInterrupted()) {

                synchronized (this) {

                    while (upStops.isEmpty() &&
                        downStops.isEmpty()) {

                        currentDirection = Directions.IDLE;
                        currentState = ElevatorState.IDLE;

                        wait();
                    }

                    if (currentDirection == Directions.IDLE) {

                        if (!upStops.isEmpty()) {
                            currentDirection = Directions.UP;
                        } else {
                            currentDirection = Directions.DOWN;
                        }
                    }

                    if (currentDirection == Directions.UP) {

                        if (!upStops.isEmpty()) {

                            if (upStops.peek() == currentFloor) {

                                currentState = ElevatorState.DOOR_OPEN;

                                System.out.println(
                                    "Elevator " + id +
                                    ": Door Open at " + currentFloor
                                );

                                upStops.poll();

                            } else {
                                currentState = ElevatorState.MOVING;
                                currentFloor++;
                            }

                        } else {
                            currentDirection = Directions.DOWN;
                        }

                    } else if (currentDirection == Directions.DOWN) {

                        if (!downStops.isEmpty()) {

                            if (downStops.peek() == currentFloor) {

                                currentState = ElevatorState.DOOR_OPEN;

                                System.out.println(
                                    "Elevator " + id +
                                    ": Door Open at " + currentFloor
                                );

                                downStops.poll();

                            } else {
                                currentState = ElevatorState.MOVING;
                                currentFloor--;
                            }

                        } else {
                            currentDirection = Directions.UP;
                        }
                    }
                }

                // Delay outside the synchronized block
                Thread.sleep(1000);

                synchronized (this) {
                    if (currentState == ElevatorState.DOOR_OPEN) {
                        currentState = ElevatorState.DOOR_CLOSED;
                        System.out.println("Elevator " + id + ": Door Closed");
                    }
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized int getCurrentFloor() {
    return currentFloor;
}
}