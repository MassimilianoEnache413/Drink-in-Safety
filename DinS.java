package DrinkInSafety;

import java.util.logging.Level;
import java.util.logging.Logger;
import com.fazecast.jSerialComm.*;
import java.awt.Color;
/**
 *
 * @author 4ainfgr14
 */
public class DinS extends javax.swing.JFrame 
{
    private static SerialPort comPorts[];
    private static int port=-1;
    public static SerialPort comPort;
    public static StringBuilder text=new StringBuilder();
    
    public DinS() 
    {
        initComponents();
        Barra.setLocation(-300,800);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        UtenteLogin = new javax.swing.JFrame();
        jSeparator2 = new javax.swing.JSeparator();
        TitoloLogin = new javax.swing.JLabel();
        BBackLogin = new java.awt.Button();
        Testing = new javax.swing.JFrame();
        jLabel1 = new javax.swing.JLabel();
        jFrame1 = new javax.swing.JFrame();
        IniziaTest = new java.awt.Button();
        BBarra = new java.awt.Button();
        jSeparator1 = new javax.swing.JSeparator();
        Titolo = new javax.swing.JLabel();
        Barra = new javax.swing.JPanel();
        BMenuPrinc = new javax.swing.JButton();
        BUtente = new javax.swing.JButton();

        UtenteLogin.setMinimumSize(new java.awt.Dimension(800, 800));

        TitoloLogin.setFont(new java.awt.Font("Courier New", 1, 36)); // NOI18N
        TitoloLogin.setText("Login");

        BBackLogin.setActionCommand("←");
        BBackLogin.setFont(new java.awt.Font("Dialog", 0, 67)); // NOI18N
        BBackLogin.setLabel("←");
        BBackLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BBackLoginActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout UtenteLoginLayout = new javax.swing.GroupLayout(UtenteLogin.getContentPane());
        UtenteLogin.getContentPane().setLayout(UtenteLoginLayout);
        UtenteLoginLayout.setHorizontalGroup(
            UtenteLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, UtenteLoginLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BBackLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TitoloLogin)
                .addContainerGap(595, Short.MAX_VALUE))
            .addComponent(jSeparator2)
        );
        UtenteLoginLayout.setVerticalGroup(
            UtenteLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(UtenteLoginLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(UtenteLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BBackLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TitoloLogin, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(692, Short.MAX_VALUE))
        );

        Testing.setMaximumSize(new java.awt.Dimension(800, 800));
        Testing.setMinimumSize(new java.awt.Dimension(800, 800));

        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 36)); // NOI18N
        jLabel1.setText("wawa");

        javax.swing.GroupLayout TestingLayout = new javax.swing.GroupLayout(Testing.getContentPane());
        Testing.getContentPane().setLayout(TestingLayout);
        TestingLayout.setHorizontalGroup(
            TestingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TestingLayout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 540, Short.MAX_VALUE))
        );
        TestingLayout.setVerticalGroup(
            TestingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TestingLayout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 503, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(800, 800));
        setMinimumSize(new java.awt.Dimension(800, 800));
        setPreferredSize(new java.awt.Dimension(800, 800));
        setResizable(false);

        IniziaTest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IniziaTestActionPerformed(evt);
            }
        });

        BBarra.setFont(new java.awt.Font("Dialog", 0, 67)); // NOI18N
        BBarra.setLabel("≡");
        BBarra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BBarraActionPerformed(evt);
            }
        });

        Titolo.setFont(new java.awt.Font("Courier New", 1, 36)); // NOI18N
        Titolo.setText("Drink-in'-Safety");

        Barra.setBackground(new java.awt.Color(0, 0, 0));
        Barra.setAlignmentX(0.0F);
        Barra.setAlignmentY(0.0F);
        Barra.setMinimumSize(new java.awt.Dimension(300, 800));
        Barra.setPreferredSize(new java.awt.Dimension(300, 800));

        BMenuPrinc.setFont(new java.awt.Font("Courier New", 1, 24)); // NOI18N
        BMenuPrinc.setBorderPainted(false);
        BMenuPrinc.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BMenuPrinc.setLabel("Menu' Principale");
        BMenuPrinc.setMaximumSize(new java.awt.Dimension(300, 108));
        BMenuPrinc.setMinimumSize(new java.awt.Dimension(300, 108));
        BMenuPrinc.setOpaque(false);
        BMenuPrinc.setPreferredSize(new java.awt.Dimension(300, 108));
        BMenuPrinc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BMenuPrincActionPerformed(evt);
            }
        });

        BUtente.setFont(new java.awt.Font("Courier New", 1, 24)); // NOI18N
        BUtente.setText("Utente");
        BUtente.setBorderPainted(false);
        BUtente.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BUtente.setMaximumSize(new java.awt.Dimension(300, 108));
        BUtente.setMinimumSize(new java.awt.Dimension(300, 108));
        BUtente.setOpaque(false);
        BUtente.setPreferredSize(new java.awt.Dimension(300, 108));
        BUtente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BUtenteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout BarraLayout = new javax.swing.GroupLayout(Barra);
        Barra.setLayout(BarraLayout);
        BarraLayout.setHorizontalGroup(
            BarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BarraLayout.createSequentialGroup()
                .addGroup(BarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BMenuPrinc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BUtente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        BarraLayout.setVerticalGroup(
            BarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BarraLayout.createSequentialGroup()
                .addComponent(BMenuPrinc, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(BUtente, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 582, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(IniziaTest, javax.swing.GroupLayout.PREFERRED_SIZE, 639, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(BBarra, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Titolo))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Barra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BBarra, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(Titolo, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(IniziaTest, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87))
            .addGroup(layout.createSequentialGroup()
                .addComponent(Barra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    private void IniziaTestActionPerformed(java.awt.event.ActionEvent evt) {                                           
        ControlloConnessioneArduino();
        if(port>=0)
        {
            DinS.super.setVisible(false);
            Testing.setVisible(true);
            
            Runnable A1 = new Testa(); 
            Thread T1 = new Thread(A1);
            
            T1.start(); 
        }
    }                                          

    private void BBarraActionPerformed(java.awt.event.ActionEvent evt) {                                       
        if(Barra.getX()==-300||Barra.getX()>800)
        {
            Runnable A1 = new EstendiBarraLaterale(); 
            Thread T1 = new Thread(A1);
            
            T1.start();
        }
        else
        {
            Runnable A1 = new RetraiBarraLaterale(); 
            Thread T1 = new Thread(A1);
            
            T1.start(); 
        }
    }                                      

    private void BMenuPrincActionPerformed(java.awt.event.ActionEvent evt) {                                           
        Runnable A1 = new RetraiBarraLaterale(); 
        Thread T1 = new Thread(A1);
           
        T1.start();
    }                                          

    private void BUtenteActionPerformed(java.awt.event.ActionEvent evt) {                                        
        DinS.super.setVisible(false);
        UtenteLogin.setVisible(true);
    }                                       

    private void BBackLoginActionPerformed(java.awt.event.ActionEvent evt) {                                           
        DinS.super.setVisible(true);
        UtenteLogin.setVisible(false);
    }                                          

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DinS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DinS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DinS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DinS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DinS().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private java.awt.Button BBackLogin;
    private java.awt.Button BBarra;
    private javax.swing.JButton BMenuPrinc;
    private javax.swing.JButton BUtente;
    private javax.swing.JPanel Barra;
    private java.awt.Button IniziaTest;
    private javax.swing.JFrame Testing;
    private javax.swing.JLabel Titolo;
    private javax.swing.JLabel TitoloLogin;
    private javax.swing.JFrame UtenteLogin;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    // End of variables declaration                   

    private class EstendiBarraLaterale implements Runnable 
    {
        public EstendiBarraLaterale()
        {}
        public void run() 
        {
            try 
            {          
                Barra.setLocation(-300,800);
                for(int i=0;i<50;i++)
                {
                    BBarra.setLocation((i*6)+10,BBarra.getY());
                    Barra.setLocation(Barra.getX()+6, 0);
                    IniziaTest.setSize((int)(IniziaTest.getWidth()-6),IniziaTest.getHeight());
                    IniziaTest.setLocation((int)(i*6)+80,IniziaTest.getY());
                    Titolo.setLocation((i*6)+28+BBarra.getWidth(),Titolo.getY());
                    Thread.sleep(1);
                }
            } 
            catch (InterruptedException ex)
            {
                Logger.getLogger(DinS.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    private class RetraiBarraLaterale implements Runnable
    {
        public RetraiBarraLaterale()
        {}
        public void run()
        {
            try
            {
                    for(int i=0;i<50;i++)
                    {
                        BBarra.setLocation(BBarra.getX()-6,BBarra.getY());
                        Barra.setLocation(Barra.getX()-6, 0);
                        IniziaTest.setSize((int)(IniziaTest.getWidth()+6),IniziaTest.getHeight());
                        IniziaTest.setLocation((int)(IniziaTest.getX()-6),IniziaTest.getY());
                        Titolo.setLocation(Titolo.getX()-6,Titolo.getY());
                        Thread.sleep(1);
                    }
            }
            catch(InterruptedException ex)
            {
                Logger.getLogger(DinS.class.getName()).log(Level.SEVERE,null,ex);
            }
        }
    } 
    
     private void ControlloConnessioneArduino()
    {
        try
        {
            comPorts = SerialPort.getCommPorts();
            if(comPorts.length<1)
            {IniziaTest.setLabel("Nessuna porta trovata. Collega l'Arduino!"); return;}
            for (int i = 0; i < comPorts.length; i++)   
            { 
                System.out.println("comPort[" + i + "] = " + comPorts[i].getDescriptivePortName());
            }
            System.out.print("Testando porte..\n");
            for(int i=0;i<comPorts.length;i++)
            {
                if(comPorts[i].getDescriptivePortName().contains("Arduino Uno") || comPorts[i].getDescriptivePortName().contains("Arduino UNO")) 
                {
                    System.out.println("Trovato l'Arduino!");
                    port = i; 
                    comPort = SerialPort.getCommPorts()[port];
                    System.out.println("Provando ad aprire " +  comPorts[port].getDescriptivePortName() + "...\n");
                    if(!comPort.openPort()) 
                    { System.out.println("Fallito ad aprirlo :( \nControlla se l'Arduino non sta venendo usato da un'altro programma!"); port=-1; return; }
                    System.out.println("Aperta la porta " + comPorts[port].getDescriptivePortName() + " !! :D\n");
                    comPort.setBaudRate(9600);
                }
            }
            if(port<0)
            {
                IniziaTest.setBackground(new Color(200,200,200));
                IniziaTest.setLabel("Non trovo l'Arduino! Ricordati di collegarlo! Se e' gia' collegato, cazzi tuoi non so cosa dirti");
                for(int i=0;i<115;i++)
                {
                    if(IniziaTest.getBackground().getRed()!=255)
                    {
                        IniziaTest.setBackground(new Color(IniziaTest.getBackground().getRed()+1,IniziaTest.getBackground().getGreen()-1,IniziaTest.getBackground().getBlue()-1));
                    }
                    else
                    {
                        IniziaTest.setBackground(new Color(IniziaTest.getBackground().getRed(),IniziaTest.getBackground().getGreen()-1,IniziaTest.getBackground().getBlue()-1));
                    }
                    Thread.sleep(5);
                }
                return;
            }
        }
        catch(InterruptedException ex)
        {
            Logger.getLogger(DinS.class.getName()).log(Level.SEVERE,null,ex);
        }
    }
    
    private class Testa implements Runnable
    {
        Testa()
        {
            
        }
        
        public void run()
        {
            try 
            {
                while (true)
                {
                if(comPort.bytesAvailable() > 0) 
                {
                    byte[] data = new byte[10];
                    comPort.readBytes(data,1);
                    System.out.print((char)data[0]);
                    if((char)data[0] >= ' ') 
                    text.append((char)data[0]);  // if printable append to text
                    else if((char)data[0]== '\n')
                    {text.setLength(0);}
                    
                    if(text.length()==3)
                    {
                        jLabel1.setText(text.substring(0));
                    }
                }
            Thread.sleep(25);


         }
       } catch (Exception e) { e.printStackTrace(); }
       comPorts[port].closePort();    
        }
    }
}
