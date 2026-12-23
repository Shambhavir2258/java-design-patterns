package InterviewQuestions;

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

}


class ElevatorSystem {

    private List<Elevator> elevators = new ArrayList<>();
    private List<Thread> threads = new ArrayList<>();

    private SchedulingAlgorithm schedulingAlgorithm;

    public void requestElevator(Request request) {

        Elevator elevator =
            schedulingAlgorithm.getElevator(elevators);

        elevator.assignRequest(request);
    }

    public void startElevatorSystem(int count) {

        // Thread initialization

        for (int i = 0; i < count; i++) {

            Elevator elevator = new Elevator();

            Thread thread = new Thread(elevator);

            elevators.add(elevator);
            threads.add(thread);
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

}


interface SchedulingAlgorithm {

    Elevator getElevator(List<Elevator> elevators);

}


class nearestElevator implements SchedulingAlgorithm {

    @Override
    public Elevator getElevator(List<Elevator> elevators) {

        // TODO: Find the nearest suitable elevator.

        return null;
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

    private Directions currentDirection = Directions.IDLE;


    public void assignRequest(Request request) {

        // TODO: Assign the request to the appropriate queue.

    }


    @Override
    public void run() {

        while (isRunning) {

            // TODO: Process elevator requests.

        }
    }
}