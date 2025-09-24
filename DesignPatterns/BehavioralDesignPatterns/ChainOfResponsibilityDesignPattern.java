package DesignPatterns.BehavioralDesignPatterns;

abstract class Approver {
    public Approver nextApprover;
    public Approver(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    abstract void processLeaveRequest(int leaveDays);
}

class Supervisor extends Approver {
    Supervisor(Approver approver) {
        super(approver);
    }

    @Override
    public void processLeaveRequest(int leaveDays) {
        if (leaveDays <= 3) {
            System.out.println("Leave request has been approved by Supervisor...");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(leaveDays);
        } else {
            System.out.println("Leave request has been denied...");
        }
    }
}

class Manager extends Approver {
    Manager(Approver approver) {
        super(approver);
    }

    @Override
    public void processLeaveRequest(int leaveDays) {
        if (leaveDays <= 7) {
            System.out.println("Leave request has been approved by Manager...");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(leaveDays);
        } else {
            System.out.println("Leave request has been denied...");
        }
    }
}

class Director extends Approver {
    Director(Approver approver) {
        super(approver);
    }

    @Override
    public void processLeaveRequest(int leaveDays) {
        if (leaveDays <= 14) {
            System.out.println("Leave request has been approved by Director...");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(leaveDays);
        } else {
            System.out.println("Leave request has been denied...");
        }
    }
}

public class ChainOfResponsibilityDesignPattern {
    public static void main(String[] args) {
        Director director = new Director(null);
        Manager manager = new Manager(director);
        Supervisor supervisor = new Supervisor(manager);
        supervisor.processLeaveRequest(14);
    }
}
