package lab4;

interface WebServer {

    void launchWebApp();

}

class TomcatWebServer implements WebServer {

    @Override
    public void launchWebApp() {
        System.out.println("Running web application on Tomcat");
    }

}

class ApacheWebServer implements WebServer {

    @Override
    public void launchWebApp() {
        System.out.println("Running web application on Apache");
    }

}

class WebFrameworkStarter {

    private WebServer webServer;

    public WebFrameworkStarter(WebServer webServer) {
        this.webServer = webServer;
    }

    public void startWebApplication() {
        System.out.println("Initializing web application with WebFramework....");
        webServer.launchWebApp();
    }

    public void setWebServer(WebServer webServer) {
        this.webServer = webServer;
    }

}

public class WebServerStrategy {

    public static void main(String[] args) {
        WebFrameworkStarter webFrameworkStarter = new WebFrameworkStarter(new TomcatWebServer());

        webFrameworkStarter.startWebApplication();

        webFrameworkStarter.setWebServer(new ApacheWebServer());
        webFrameworkStarter.startWebApplication();

        /*
        Initializing web application with WebFramework....
        Running web application on Tomcat

        Initializing web application with WebFramework....
        Running web application on Apache

         */
    }

}
