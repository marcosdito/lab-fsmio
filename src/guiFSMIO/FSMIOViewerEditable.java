package guiFSMIO;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

import FSMIO.FSMIO;
import FSMIO.Transition;
//import FSMIO.TransitionFunction;
import FSMIO.State;

/**
 * FSMIOViewerEditable is the main class for interactively creating, serializing or load a serialized FSMIO and then executing it.
 * 
 * To launch the application, create a new instance of this class
 * 
 * @author LECOMTE Benjamin / RIBIERE Matthieu / MANCEAU Thibaut / DAUTREY Marin / LORIN Vincent (Grenoble INP-Esisar students) 
 * @author ioannis.parissis@grenoble-inp.fr, jeremie.battiston@grenoble-inp.org, alexis.charpentier@grenoble-inp.org
 * @version 3.0
 */
public class FSMIOViewerEditable<T1,T2>
{
    // Constantes:
	private static final String VERSION = "3.0";
    private static JFileChooser fileChooser = new JFileChooser(System.getProperty("user.dir"));

    // Champs:
    private JFrame frame;
    private JTextArea textArea;
	private JTextArea fsmioCoverText;
    private JLabel filenameLabel;
    private JLabel statusLabel;
    private FSMIO<T1,T2> currentFSMIO = null;
    private JMenuBar menubar;
    
    /**
     * Launching FSMIOViewerEditable
     */
    public FSMIOViewerEditable()
    {
        makeFrame();
    }

    /**
     * Reading a serialized FSMIO
     * @throws Exception 
     */
    private void openFile() throws Exception
    {
        int returnVal = fileChooser.showOpenDialog(frame); 

        if(returnVal != JFileChooser.APPROVE_OPTION) {
            return;  
        }
        File selectedFile = fileChooser.getSelectedFile(); 
        currentFSMIO = new FSMIO<T1,T2>(selectedFile.getName()); 
        textArea.setText(currentFSMIO.toString()); 

        if(currentFSMIO == null) {   
            JOptionPane.showMessageDialog(frame,
                    "The file was not in a recognized FSMIO file format.",
                    "FSMIO Load Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        showFilename(selectedFile.getName()); 
        JOptionPane.showMessageDialog(frame, selectedFile.getName(), "File loaded", JOptionPane.INFORMATION_MESSAGE); 
        showStatus("FSMIO Loaded. Current State: " + currentFSMIO.getInitialState()); 
        
        boolean addTransitionMenu = true; 
        								  
        for(int i = 0; i < menubar.getMenuCount(); i++)
        {
        	if(menubar.getMenu(i).getText().equals("Transition"))
        		addTransitionMenu = false;
        }
        if(addTransitionMenu)
        	menubar.add(getOption()); 
        this.updateFsmioText();
        frame.pack();
    }


    /**
     * Reset FSMIO components
     */
    private void close()
    {
        currentFSMIO = null;
        textArea.setText(null);
        fsmioCoverText.setText(null);
        showFilename(null);
        showStatus(VERSION);
        makeMenuBar(frame);
    }
    
    /**
     * 
     */
    private void quit()
    {
        System.exit(0);
    }
    
    /**
     * Update state and transition coverage information
     */
    private void updateFsmioText() {
		String text="States to cover :\n";
		for(State s : currentFSMIO.getStatesToCover()) {
			text = text + "\t"+s.toString()+"\n";
		}
		
		text = text + "Transitions to cover :\n";
		Iterator<Transition<T1,T2>> iter = this.currentFSMIO.getTransitionsToCover().iterator();
		while(iter.hasNext()){
			Transition<T1,T2> t = iter.next();
			text = text + ("\t"+t.getOrig().getName()+" -> "
			+t.getDest().getName()
			+" Tag= "+t.getTag() +"\n");
		}
		
		text = text + "Covered states :\n";
		for(State s : currentFSMIO.getCoveredStates()) {
			text = text + "\t"+s.toString()+"\n";
		}
		
		text = text + "Covered transitions :\n";
		iter = this.currentFSMIO.getCoveredTransitions().iterator();
		while(iter.hasNext()){
			Transition<T1,T2> t = iter.next();
			text = text + ("\t"+t.getOrig().getName()+" -> "
			+t.getDest().getName()
			+" Tag= "+t.getTag() +"\n");
		}
		this.fsmioCoverText.setText(text);
	}
    
    /**
     * Reset state and transition coverage information
     */
    private void resetCoverage() {
		currentFSMIO.resetCoverage();
		updateFsmioText();
		showStatus("Current State : " + currentFSMIO.getCurrentState());
	}
    
    /**
     * 
     */
    private void showFilename(String filename)
    {
        if(filename == null) {
            filenameLabel.setText("No FSMIO displayed.");
        }
        else {
            filenameLabel.setText("File: " + filename);
        }
    }
    
    /**
     * 
     */
    private void showStatus(String text)
    {
        statusLabel.setText(text);
    }
    
    /**
     * Building the frame
     */
    private void makeFrame()
    {
    	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    	
        frame = new JFrame("FSMIOViewerEditable");
	    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Dimension size = new Dimension(screenSize.width / 2, screenSize.height / 2); 
        frame.setPreferredSize(size);
        makeMenuBar(frame); 

        Container contentPane = frame.getContentPane();
        
        contentPane.setLayout(new BorderLayout(6, 6));
        
        filenameLabel = new JLabel(); 
        contentPane.add(filenameLabel, BorderLayout.NORTH);

        textArea = new JTextArea(); 
        textArea.setEditable(false);
        contentPane.add(textArea, BorderLayout.CENTER);
        textArea.append("No FSMIO. Open a .ser file to load a FSMIO.\nThe content of the file will appear here.");
        
	    fsmioCoverText = new JTextArea("State and transitions to cover", 20, 30);
	    contentPane.add(fsmioCoverText, BorderLayout.EAST);

        statusLabel = new JLabel(VERSION); 
        contentPane.add(statusLabel, BorderLayout.SOUTH);
                
        showFilename(null);
        frame.pack();
        
        frame.setLocation(screenSize.width/2 - frame.getWidth()/2, screenSize.height/2 - frame.getHeight()/2);
        
        frame.setVisible(true);
    }
    
    /**
     * 
     */
    private void makeMenuBar(JFrame frame)
    {
        menubar = new JMenuBar();
        frame.setJMenuBar(menubar);
        
        JMenu menu;
        JMenuItem item;
        
        menu = new JMenu("File");
        menubar.add(menu);
        
        item = new JMenuItem("Open");
            item.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK)); 
            item.addActionListener(new ActionListener() {
                               public void actionPerformed(ActionEvent e) { 
                            	   try {
                            		   openFile(); 
                            	   } catch (Exception e1) {
                            		   e1.printStackTrace();
                            	   } }
                           	});
        menu.add(item);

        item = new JMenuItem("Close");
            item.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, KeyEvent.CTRL_DOWN_MASK));
            item.addActionListener(new ActionListener() {
                               public void actionPerformed(ActionEvent e) { close(); }
                           });
        menu.add(item);
        menu.addSeparator();
        
        item = new JMenuItem("Quit");
            item.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK)); 
            item.addActionListener(new ActionListener() {
                               public void actionPerformed(ActionEvent e) { quit(); }
                           });
        menu.add(item);
        
       createFSMIO(); 

    }
    
    /**
     * 
     */
    private JMenu getOption() {
    	JMenu menu = new JMenu("Transition");
    	JMenuItem item;
    		
        item = new JMenuItem("Reset coverage");
        item.addActionListener(new ActionListener() {
                           public void actionPerformed(ActionEvent e) { resetCoverage(); }
                       });
        menu.add(item);
		item = new JMenuItem("Reset");
		item.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								showStatus("Current State: " + currentFSMIO.getInitialState());
								currentFSMIO.reset();
							}
						});
		menu.add(item);
		
		ArrayList<T1> inputs = new ArrayList<>();
		for(Transition<T1,T2> transition : currentFSMIO.gettf().getTransitions())
		{
			boolean addTransition = true;
			for(T1 in : inputs)
			{
				if(transition.getTag().getInput().equals(in)) 
					addTransition = false;
			}
			if(addTransition)
				inputs.add(transition.getTag().getInput());
		}
		
		for(final T1 in : inputs)
		{
			item = new JMenuItem(in.toString());
			item.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					try {
						T2 out = currentFSMIO.doTransition(in);
						updateFsmioText();
						showStatus("New State: " + currentFSMIO.getCurrentState() + ". Output: " + out);
					} /*catch (ParametresInvalides exc) {
						showStatus("Invalid Transition");
					}*/ catch (Exception e1) {
						e1.printStackTrace();
					}
					
				}
			});
			menu.add(item);
		}
      
		return menu;
	}
    
    private void createFSMIO()
    {
    	boolean addEditMenu = true; 
		  						
        for(int i = 0; i < menubar.getMenuCount(); i++)
        {
        	if(menubar.getMenu(i).getText().equals("Edit"))
        		addEditMenu = false;
        }
        if(!addEditMenu)
        	return;
        
    	JMenu menu = new JMenu("Edit");
    	menubar.add(menu);
    	JMenuItem item;
    	
    	item = new JMenuItem("Add State");
		item.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
						        State input = new State(JOptionPane.showInputDialog(frame, "Input a state name", "Add state", JOptionPane.INFORMATION_MESSAGE));
						        try {
									currentFSMIO.addState(input); 
								} catch (NullPointerException exc) {
									currentFSMIO = new FSMIO<T1,T2>(input); 
								} catch (Exception e1) {
									e1.printStackTrace();
								}
						        textArea.setText(currentFSMIO.toString()); 
						        updateFsmioText();
							}
						});
		menu.add(item);
		
		item = new JMenuItem("Remove State");
		item.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								State input = new State(JOptionPane.showInputDialog(frame, "Input a state name", "Remove state", JOptionPane.INFORMATION_MESSAGE));
								currentFSMIO.removeState(input); 
								textArea.setText(currentFSMIO.toString());
								updateFsmioText();
							}
						});
		menu.add(item);
		
		item = new JMenuItem("Add Transition");
		item.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								JPanel panel = new JPanel();
								JTextField originField = new JTextField(10);
								JTextField destinationField = new JTextField(10);
								JTextField inputField = new JTextField(10);
								JTextField outputField = new JTextField(10);
								
								panel.add(new JLabel("Origin State : "));
								panel.add(originField);
								panel.add(new JLabel("Destination State : "));
								panel.add(destinationField);
								panel.add(new JLabel("Tag input : "));
								panel.add(inputField);
								panel.add(new JLabel("Tag output : "));
								panel.add(outputField);
								
								JOptionPane.showConfirmDialog(frame, panel);
								
								State orig = new State(originField.getText());
								State dest = new State(destinationField.getText());
						        try {
									currentFSMIO.addTransition(orig, (T1)inputField.getText(), (T2)outputField.getText(), dest);
								} catch (Exception e1) {
									e1.printStackTrace();
								}
						        textArea.setText(currentFSMIO.toString()); 
						        updateFsmioText();
						        for(int i = 0; i < menubar.getMenuCount(); i++)
						        {
						        	if(menubar.getMenu(i).getText().equals("Transition"))
						        	{
						        		menubar.remove(i);
						        	}
						        }						        	
						        menubar.add(getOption());
							}
						});
		menu.add(item);
		
		item = new JMenuItem("Remove Transition");
		item.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								String[] choices = new String[100];
								for(int i = 0; i < currentFSMIO.gettf().getTransitions().size(); i++)
								{
									choices[i] = currentFSMIO.gettf().getTransitions().get(i).toString();
								}
								JPanel panel = new JPanel();
								JComboBox<String> cb = new JComboBox<>(choices);
								panel.add(cb);
								
								JOptionPane.showMessageDialog(frame, panel, "Remove Transition", JOptionPane.INFORMATION_MESSAGE);
								int index = cb.getSelectedIndex();
								currentFSMIO.removeTransition(index); 
								textArea.setText(currentFSMIO.toString());
								updateFsmioText();
								for(int i = 0; i < menubar.getMenuCount(); i++)
						        {
						        	if(menubar.getMenu(i).getText().equals("Transition"))
						        	{
						        		menubar.remove(i);
						        	}
						        }						        	
						        menubar.add(getOption());
							}
						});
		menu.add(item);
		menu.addSeparator();
		
		item = new JMenuItem("Confirm & save");
		item.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								String filename = JOptionPane.showInputDialog(frame, "Input a file name", "Save", JOptionPane.INFORMATION_MESSAGE);
								currentFSMIO.saveObject(filename);
								
								showFilename(filename);
						        JOptionPane.showMessageDialog(frame, filename, "File loaded", JOptionPane.INFORMATION_MESSAGE);
						        showStatus("FSMIO Loaded. Current State: " + currentFSMIO.getInitialState()); 
							}
						});
		menu.add(item);
		
		return;
    }
}
