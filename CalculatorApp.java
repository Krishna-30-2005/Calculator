//calculator demo
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Calculator extends JFrame
{
	String op,exp1,exp2;
	JTextField Numbertxt;
	JButton btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btn0,plusbtn,minusbtn,multiplybtn,divbtn,clearbtn,equalsbtn,dotbtn,negatebtn,deletebtn;
	Calculator()
	{
		op="";
		setTitle("CALCULATOR");
		setLayout(null);
		setSize(260,450);		
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setBackground(new Color(0,0,0));
		setVisible(true);
		
		Numbertxt=new JTextField("0");
		Numbertxt.setBounds(5,20,235,60);
		Numbertxt.setFont(new Font("ARIAL",Font.PLAIN,35));
		Numbertxt.setHorizontalAlignment(JTextField.RIGHT);
		Numbertxt.setEditable(false);
		add(Numbertxt);
		
		btn1=new JButton("1");
		btn1.setBounds(5,220,55,55);
		btn1.setBackground(new Color(195,170,120));
		add(btn1);
		
		btn1.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="1";
				Numbertxt.setText(exp);
			}
		});
		
		btn2=new JButton("2");
		btn2.setBounds(65,220,55,55);
		btn2.setBackground(new Color(195,170,120));
		add(btn2);
		
		btn2.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="2";
				Numbertxt.setText(exp);
			}
		});
		
		btn3=new JButton("3");
		btn3.setBounds(125,220,55,55);
		btn3.setBackground(new Color(195,170,120));
		add(btn3);
		
		btn3.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="3";
				Numbertxt.setText(exp);
			}
		});
		
		btn4=new JButton("4");
		btn4.setBounds(5,155,55,55);
		btn4.setBackground(new Color(195,170,120));
		add(btn4);
		
		btn4.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="4";
				Numbertxt.setText(exp);
			}
		});
		
		btn5=new JButton("5");
		btn5.setBounds(65,155,55,55);
		btn5.setBackground(new Color(195,170,120));
		add(btn5);
		
		btn5.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="5";
				Numbertxt.setText(exp);
			}
		});
		
		btn6=new JButton("6");
		btn6.setBounds(125,155,55,55);
		btn6.setBackground(new Color(195,170,120));
		add(btn6);
		
		btn6.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="6";
				Numbertxt.setText(exp);
			}
		});
		
		btn7=new JButton("7");
		btn7.setBounds(5,90,55,55);
		btn7.setBackground(new Color(195,170,120));
		add(btn7);
		
		btn7.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="7";
				Numbertxt.setText(exp);
			}
		});
		
		btn8=new JButton("8");
		btn8.setBounds(65,90,55,55);
		btn8.setBackground(new Color(195,170,120));
		add(btn8);
		
		btn8.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="8";
				Numbertxt.setText(exp);
			}
		});
		
		btn9=new JButton("9");
		btn9.setBounds(125,90,55,55);
		btn9.setBackground(new Color(195,170,120));
		add(btn9);
		
		btn9.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="9";
				Numbertxt.setText(exp);
			}
		});
		
		btn0=new JButton("0");
		btn0.setBounds(65,285,55,55);
		btn0.setBackground(new Color(195,170,120));
		add(btn0);
		
		btn0.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if (Numbertxt.getText().toString().equals("0"))
					Numbertxt.setText("");
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				String exp=Numbertxt.getText();
				exp+="0";
				Numbertxt.setText(exp);
			}
		});
	
		plusbtn=new JButton("+");
		plusbtn.setBounds(185,220,55,55);
		plusbtn.setBackground(new Color(195,170,120));
		add(plusbtn);
		
		plusbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				exp1=Numbertxt.getText();
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				Numbertxt.setText("");
				op="+";
			}
		});
		
		minusbtn=new JButton("-");
		minusbtn.setBounds(185,155,55,55);
		minusbtn.setBackground(new Color(195,170,120));
		add(minusbtn);
		
		minusbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				exp1=Numbertxt.getText();
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				Numbertxt.setText("");
				op="-";
			}
		});
		
		multiplybtn=new JButton("X");
		multiplybtn.setBounds(185,90,55,55);
		multiplybtn.setBackground(new Color(195,170,120));
		add(multiplybtn);
		
		multiplybtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				exp1=Numbertxt.getText();
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				Numbertxt.setText("");
				op="*";
			}
		});
		
		divbtn=new JButton("/");
		divbtn.setBounds(185,285,55,55);
		divbtn.setBackground(new Color(195,170,120));
		add(divbtn);
		
		divbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				exp1=Numbertxt.getText();
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				Numbertxt.setText("");
				op="/";
			}
		});
		
		dotbtn=new JButton(".");
		dotbtn.setBounds(5,285,55,55);
		dotbtn.setBackground(new Color(195,170,120));
		add(dotbtn);
		
		dotbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String exp=Numbertxt.getText();
				if(exp.contains("."))
				{
					return;
				}
				if(Numbertxt.getText().equals("Error") || Numbertxt.getText().equals("Math Error"))
					return;
				if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
				{
					exp+=".";
					Numbertxt.setText(exp);
				}
			}
		});
		
		negatebtn=new JButton("(-)");
		negatebtn.setBounds(5,350,75,55);
		negatebtn.setBackground(new Color(195,170,120));
		add(negatebtn);
		
		negatebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				try
				{
					String exp=Numbertxt.getText();
					if(exp.equals(""))
					{
						Numbertxt.setText("Error");
					}
					if(exp.equals("0"))
					{
						Numbertxt.setText("0");
					}
					else
					{
						double t1=Double.parseDouble(exp);
						double t2=(-1)*t1;
						Numbertxt.setText(String.valueOf(t2));
					}
				}
				catch(NumberFormatException ne)
				{
					Numbertxt.setText("Error");
				}
			}
		});
		
		deletebtn=new JButton("Del");
		deletebtn.setBounds(85,350,75,55);
		deletebtn.setBackground(new Color(195,170,120));
		add(deletebtn);
		
		deletebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String exp=Numbertxt.getText();
				if(exp.equals("0"))
				{
					return;
				}
				if(exp.equals("Error") || exp.equals("Math Error"))
				{
					return;
				}
				else
				{
					String tempexp=exp.substring(0,exp.length()-1);
					if(tempexp.isEmpty())
					{
						Numbertxt.setText("0");
					}
					else
					{
						Numbertxt.setText(tempexp);
					}
				}
			}
		});
		
		clearbtn=new JButton("C");
		clearbtn.setBounds(165,350,75,55);
		clearbtn.setBackground(new Color(195,170,120));
		add(clearbtn);
		
		clearbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				Numbertxt.setText("0");
			}
		});
		
		equalsbtn=new JButton("=");
		equalsbtn.setBounds(125,285,55,55);
		equalsbtn.setBackground(new Color(195,170,120));
		add(equalsbtn);
		
		equalsbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				try
				{	
					if(op.isEmpty())
					{
						return;
					}
					
					double temp1=Double.parseDouble(exp1);
					double result;
					
					if(op.equals("+"))
					{
						exp2=Numbertxt.getText();
						if(exp2.equals(""))
						{
							exp2=exp1;
							double temp2=Double.parseDouble(exp2);
							result=temp1+temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						else
						{
							double temp2=Double.parseDouble(exp2);
							result=temp1+temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						exp1="0";
						exp2="0";
						op="";
					}
					else if(op.equals("-"))
					{
						exp2=Numbertxt.getText();
						if(exp2.equals(""))
						{
							exp2=exp1;
							double temp2=Double.parseDouble(exp2);
							result=temp1-temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						else
						{
							double temp2=Double.parseDouble(exp2);
							result=temp1-temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						exp1="0";
						exp2="0";
						op="";
					}
					else if(op.equals("*"))
					{
						exp2=Numbertxt.getText();
						if(exp2.equals(""))
						{
							exp2=exp1;
							double temp2=Double.parseDouble(exp2);
							result=temp1*temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						else
						{
							double temp2=Double.parseDouble(exp2);
							result=temp1*temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						exp1="0";
						exp2="0";
						op="";
					}
					else if(op.equals("/"))
					{
						exp2=Numbertxt.getText();
						if(exp2.equals(""))
						{
							exp2=exp1;
							double temp2=Double.parseDouble(exp2);
							result=temp1/temp2;
							Numbertxt.setText(String.format("%.8f",result));
						}
						else
						{
							double temp2=Double.parseDouble(exp2);
							if(temp2==0)
							{
								Numbertxt.setText("Math Error");
							}
							else
							{
								result=temp1/temp2;
								Numbertxt.setText(String.format("%.8f",result));
							}
						}
						exp1="";
						exp2="";
						op="";
					}
				}
				catch(Exception e)
				{
					Numbertxt.setText("Error");
				}
			}
		});
		validate();
		repaint();
	}
}

class CalculatorApp1
{
	public static void main(String args[])
	{
		new Calculator();
	}
}