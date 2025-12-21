package threads;
import javax.swing.*;
public class LoaderThread extends Thread {
    private JProgressBar progressBar; private volatile boolean running=true;
    public LoaderThread(JProgressBar pb){ this.progressBar=pb; }
    @Override public void run(){ try{ int v=0; while(running && v<=100){ final int cur=v; javax.swing.SwingUtilities.invokeLater(()->progressBar.setValue(cur)); Thread.sleep(120); v+=5; } }catch(InterruptedException e){} }
    public void finish(){ running=false; }
}
