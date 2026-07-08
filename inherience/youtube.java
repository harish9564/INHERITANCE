class app {
    void appName() {
        System.out.println("App Name : Youtube");
    }
}

class channelName extends app {
    void java() {
        System.out.println("Channel Name : Java Class");
    }
}

class content extends app {
    void videoName() {
        System.out.println("Content Name : OOP");
    }
}

class channelName2 extends app {
    void village () {
        System.out.println("Channel Name : Village Cooking");
    }
}

class content2 extends app {
    void videoName2() {
        System.out.println("Content Name : chicken 65");
    }
}

public class youtube {
    public static void main(String[] args) {
        content j = new content();
        j.appName();
        j.videoName();
        content ja = new content();
    }
}
