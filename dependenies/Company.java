class Company {
    static void generate() {
        System.out.println("Company: Product roadmap generated.");
        CEO.supervise();
    }
}

class CEO {
    static void supervise() {
        System.out.println("CEO: Overseeing company vision.");
        Executive.execute();
    }
}

class Executive {
    static void execute() {
        System.out.println("Executive: Executing high-level strategy.");
        Director.decision();
    }
}

class Director {
    static void decision() {
        System.out.println("Director: Finalizing project decisions.");
        SeniorManager.coOrdinate();
    }
}

class SeniorManager {
    static void coOrdinate() {
        System.out.println("SeniorManager: Coordinating across departments.");
        Manager.manage();
    }
}

class Manager {
    static void manage() {
        System.out.println("Manager: Managing team resources.");
        Team.develop();
    }
}

class Team {
    static void develop() {
        System.out.println("Team: Starting development phase.");
        TeamLead.guide();
    }
}

class TeamLead {
    static void guide() {
        System.out.println("TeamLead: Guiding the technical implementation.");
        SeniorEngineer.design();
    }
}

class SeniorEngineer {
    static void design() {
        System.out.println("SeniorEngineer: Designing system architecture.");
        Engineer.code();
    }
}

class Engineer {
    static void code() {
        System.out.println("Engineer: Writing clean, modular code.");
        DevOps.cicd();
    }
}

class DevOps {
    static void cicd() {
        System.out.println("DevOps: Deploying via CI/CD pipelines.");
    }
}