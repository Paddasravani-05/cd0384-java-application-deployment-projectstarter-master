module com.udacity.catpoint.security {
    requires com.udacity.catpoint.image;
    requires java.desktop;
    requires java.prefs;
    requires com.google.gson;
    requires com.google.common;
    requires miglayout.swing;
    requires org.slf4j;

    opens com.udacity.catpoint.data;
    opens com.udacity.catpoint.service;
}
