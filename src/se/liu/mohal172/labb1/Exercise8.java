package se.liu.mohal172.labb1;

import javax.swing.*;

public class Exercise8
{
    public static void main(String[] args) {

	while (true){


	//if (askUser("Quit?") && askUser("Really?")) { return; }
	if (askUser("Quit?") && askUser("Really?")) { return; }
	}


    }


    public static boolean askUser(String question) {


	return JOptionPane.showConfirmDialog(null, question, "Quit?",JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;


    }
}
