package io.github.anik_jana.ui;

/**
 * This class is just for displaying the name of the tool
 */
public class Logo {
    public void printLogo() {

        Util.change2Blue();
        System.out.println("       _                      _____ _             _       _                             _                 _ _  __ _           ");
        System.out.println("      | |                    / ____| |           | |     | |                           (_)               | (_)/ _(_)          ");
        System.out.println("      | | __ ___   ____ _   | (___ | |_ __ _  ___| | __  | |_ _ __ __ _  ___ ___    ___ _ _ __ ___  _ __ | |_| |_ _  ___ _ __ ");
        System.out.println("  _   | |/ _` \\ \\ / / _` |   \\___ \\| __/ _` |/ __| |/ /  | __| '__/ _` |/ __/ _ \\  / __| | '_ ` _ \\| '_ \\| | |  _| |/ _ \\ '__|");
        System.out.println(" | |__| | (_| |\\ V / (_| |   ____) | || (_| | (__|   <   | |_| | | (_| | (_|  __/  \\__ \\ | | | | | | |_) | | | | | |  __/ |   ");
        System.out.println("  \\____/ \\__,_| \\_/ \\__,_|  |_____/ \\__\\__,_|\\___|_|\\_\\   \\__|_|  \\__,_|\\___\\___|  |___/_|_| |_| |_| .__/|_|_|_| |_|\\___|_|   ");
        System.out.println("                                                                                                   | |                        ");
        System.out.println("                                                                                                   |_|                        ");
        Util.change2Normal();
    }
}
