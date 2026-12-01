package com.googlecode.mp4parser.isoviewer;

import com.coremedia.iso.gui.IsoViewerPanel;
import java.awt.Component;
import java.io.File;
import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import javax.swing.JComponent;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import org.jdesktop.application.ApplicationActionMap;
import org.jdesktop.application.ApplicationContext;
import org.jdesktop.application.ResourceMap;
import org.jdesktop.application.SingleFrameApplication;

/* JADX INFO: loaded from: classes3.dex */
public class IsoViewer extends SingleFrameApplication {
    IsoViewerPanel i;
    String j = "sessionState.xml";
    ApplicationContext k = e();
    Logger l = Logger.getLogger("IsoViewer");
    File m = null;

    public IsoViewer() {
        Logger logger = Logger.getLogger("global");
        logger.setLevel(Level.FINEST);
        SimpleFormatter simpleFormatter = new SimpleFormatter();
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setFormatter(simpleFormatter);
        logger.addHandler(consoleHandler);
    }

    protected JMenuBar a(ApplicationActionMap applicationActionMap) {
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu("File");
        jMenuBar.add(jMenu);
        JMenuItem jMenuItem = new JMenuItem();
        jMenuItem.setAction(applicationActionMap.get("open-iso-file"));
        jMenu.add(jMenuItem);
        return jMenuBar;
    }

    @Override // org.jdesktop.application.Application
    protected void a(String[] strArr) {
        if (strArr.length > 0) {
            this.m = new File(strArr[0]);
        }
    }

    @Override // org.jdesktop.application.SingleFrameApplication, org.jdesktop.application.Application
    protected void i() throws Throwable {
        super.i();
        try {
            this.k.i().c(this.i, this.j);
        } catch (IOException e) {
            this.l.log(Level.WARNING, "couldn't save session", (Throwable) e);
        }
    }

    @Override // org.jdesktop.application.Application
    protected void j() {
        ResourceMap resourceMapH = this.k.h();
        IsoViewerPanel isoViewerPanel = new IsoViewerPanel(l());
        this.i = isoViewerPanel;
        resourceMapH.a(isoViewerPanel);
        this.i.a();
        try {
            File file = this.m;
            if (file != null) {
                this.i.a(file);
            } else {
                this.k.i().b((Component) this.i, this.j);
            }
        } catch (IOException e) {
            this.l.log(Level.WARNING, "couldn't restore session or open initial file given in command line", (Throwable) e);
        }
        l().setJMenuBar(a(this.k.a(this.i)));
        a((JComponent) this.i);
    }
}
