package uiu;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.GeneralPath;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.imageio.ImageIO;
import javax.swing.BoxLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.event.ChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.io.IOException;
import java.beans.PropertyChangeEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

class DrawPanel extends JPanel implements MouseListener, MouseMotionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Path2D oneDrawing = new Path2D.Double();
	private Point2D anchorPt;
	BasicStroke stroke = new BasicStroke(1);
	public static final int m = 600, n = 500;
	BufferedImage image = new BufferedImage(m,n,BufferedImage.TYPE_INT_ARGB);
	Color color;

	public void setStroke(int size) {
		this.stroke = new BasicStroke(size);
	}

	public void setColor(Color c) {
		this.color = c;
	}

	public BufferedImage getImage() {
		return image;
	}

	public void setImage(BufferedImage image1) {
		this.image = image1;
	}

	public void drawString(String str, int x, int y) {
		Graphics2D g2d = image.createGraphics();
		g2d.setPaint(color);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setFont(new Font("Tahoma", Font.PLAIN, 40));
		g2d.drawString(str, x, y);

		repaint();
	}


	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		Graphics2D g2d = image.createGraphics();

		//Graphics2D g2d = (Graphics2D) g;
		g2d.setStroke(stroke);
		g2d.setBackground(Color.WHITE);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		g2d.setPaint(color);
		if (oneDrawing != null) {
			g2d.draw(oneDrawing);
		}
		g.drawImage(image,0,0,this);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
		anchorPt = (Point2D) e.getPoint().clone();
		oneDrawing = new GeneralPath();
		oneDrawing.moveTo(anchorPt.getX(), anchorPt.getY());
		repaint();
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		oneDrawing.lineTo(e.getX(), e.getY());
		repaint();
	}

	@Override
	public void mouseReleased(final MouseEvent e) {
		if (anchorPt != null) {
			//drawings.add(oneDrawing);
			oneDrawing = null;
		}
		repaint();
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

	@Override
	public void mouseMoved(MouseEvent e) {
	}


}

public class SwingPaintDemo extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DrawPanel mainpanel;
	private JTextField textField;
	private JTextField textField_1;
	String mypath = "\\\\file\\share\\Java\\2022-2023\\dao";


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SwingPaintDemo frame = new SwingPaintDemo();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public SwingPaintDemo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 605, 485);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelNorth = new JPanel();
		contentPane.add(panelNorth, BorderLayout.NORTH);

		JSpinner spinner = new JSpinner();

		spinner.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				mainpanel.setStroke((int) (Integer) spinner.getValue());
				mainpanel.repaint();
			}
		});
		panelNorth.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JButton btnNewButton_1 = new JButton("Цвет");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color color = JColorChooser.showDialog(null, "Выбрать цвет", Color.BLACK);
				mainpanel.setColor(color);
			}
		});
		panelNorth.add(btnNewButton_1);
		spinner.setModel(new SpinnerNumberModel(Integer.valueOf(1), null, null, Integer.valueOf(1)));
		panelNorth.add(spinner);

		textField_1 = new JTextField();
		panelNorth.add(textField_1);
		textField_1.setColumns(10);

		JButton btnNewButton = new JButton("Написать");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainpanel.drawString(textField_1.getText(), 45, 45);
			}
		});
		panelNorth.add(btnNewButton);

		JPanel panelSouth = new JPanel();
		contentPane.add(panelSouth, BorderLayout.SOUTH);

		JButton btnOpenFile = new JButton("Открыть");
		btnOpenFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser = new JFileChooser();
				fileChooser.setCurrentDirectory(new File(mypath));
				FileNameExtensionFilter pngFilter = new FileNameExtensionFilter("png files (*.png)", "png");
				// add filters
				fileChooser.addChoosableFileFilter(pngFilter);
				fileChooser.setFileFilter(pngFilter);			 
				int result = fileChooser.showOpenDialog(btnOpenFile);
				if (result == JFileChooser.APPROVE_OPTION) {
					File selectedFile = fileChooser.getSelectedFile();
					//System.out.println("Selected file: " + selectedFile.getAbsolutePath());
					//
					try {
						mainpanel.setImage(ImageIO.read(selectedFile));
						mainpanel.repaint();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		});

		JButton btnNewButton_2 = new JButton("Новый");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainpanel.setImage(new BufferedImage(DrawPanel.m,DrawPanel.n,BufferedImage.TYPE_INT_ARGB));
				mainpanel.repaint();
			}
		});
		panelSouth.add(btnNewButton_2);
		panelSouth.add(btnOpenFile);

		textField = new JTextField();
		panelSouth.add(textField);
		textField.setColumns(10);

		JButton btnSave = new JButton("Сохранить");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser = new JFileChooser();
				fileChooser.setCurrentDirectory(new File(mypath));
				fileChooser.setDialogTitle("Сохранить");   
				FileNameExtensionFilter pngFilter = new FileNameExtensionFilter("png files (*.png)", "png");
				// add filters
				fileChooser.addChoosableFileFilter(pngFilter);
				fileChooser.setFileFilter(pngFilter);			 



				int userSelection = fileChooser.showSaveDialog(btnSave);
				File fileToSave; 
				if (userSelection == JFileChooser.APPROVE_OPTION) {
					fileToSave = fileChooser.getSelectedFile();
					//out.println("Save as file: " + fileToSave.getAbsolutePath());
					try {
						ImageIO.write(mainpanel.getImage(), "png", fileToSave);
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}				}

			}
		});
		panelSouth.add(btnSave);

		mainpanel = new DrawPanel();
		mainpanel.addMouseListener((MouseListener) mainpanel);
		mainpanel.addMouseMotionListener((MouseMotionListener) mainpanel);
		contentPane.add(mainpanel, BorderLayout.CENTER);


	}

}