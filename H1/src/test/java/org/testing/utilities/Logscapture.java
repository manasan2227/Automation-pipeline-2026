package org.testing.utilities;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

public class Logscapture {

    public static void takelogs(String className, String msg) {

        DOMConfigurator.configure(
            "E:\\Java selenium 2026\\automation 2026\\H1\\Layout.xml");

        Logger log = Logger.getLogger(className);

        log.info(msg);

        System.out.println("Log generated: " + msg);
    }
}