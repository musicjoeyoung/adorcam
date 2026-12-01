package org.jdesktop.application;

import java.util.logging.Logger;
import javax.swing.JFrame;

/* JADX INFO: loaded from: classes2.dex */
public class FrameView extends View {
    private JFrame c;

    static {
        Logger.getLogger(FrameView.class.getName());
    }

    public FrameView(Application application) {
        super(application);
        this.c = null;
    }

    public JFrame c() {
        if (this.c == null) {
            ResourceMap resourceMapH = b().h();
            JFrame jFrame = new JFrame(resourceMapH.a("Application.title", new Object[0]));
            this.c = jFrame;
            jFrame.setName("mainFrame");
            if (resourceMapH.c("Application.icon")) {
                this.c.setIconImage(resourceMapH.g("Application.icon").getImage());
            }
        }
        return this.c;
    }
}
