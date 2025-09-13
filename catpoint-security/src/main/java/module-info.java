module catpoint.security {
    requires catpoint.image;
    requires java.desktop;
    requires java.prefs;
    requires com.miglayout.swing;
    requires com.google.common;
    requires com.google.gson;
    requires org.slf4j;
    
    exports com.udacity.catpoint.security.application;
    exports com.udacity.catpoint.security.service;
    exports com.udacity.catpoint.security.data;
}