/*
    Main file for the san programming language.
    Copyright (C) 2026 Leo Perio

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class san {
    public static String[][] parseFile(String fileName) throws FileNotFoundException {
	File file = new File(fileName);

	int count = 0;
        try (Scanner linecount = new Scanner(file)) {
	    while (linecount.hasNextLine()) {
		linecount.nextLine();
		count++;
	    }
	}
        String[][] tokenized = new String[count][];
        try (Scanner program = new Scanner(file)) {
	    for (int i = 0; i < count; i++) {
		String newLine = program.nextLine();

		if (newLine.length() < 2) {
		    System.out.printf("Error! Line %d doesn't have enough characters!", count);
		    System.exit(1);
		}

		newLine = newLine.substring(1, newLine.length()-1);
		tokenized[i] = newLine.split(" ");
	    }
	}
	return tokenized;
    }
    
    public static int executor(String[][] program) {
	ArrayList<Integer> stack = new ArrayList<Integer>();
	int line = 0;
	while (line < program.length) {
	    String arg = program[line][0];
	    switch (arg) {
	    case "GOTO":
		line = Integer.parseInt(program[line][1])-1;
       		break;
	    case "PRINT":
          	String val = program[line][1];
		if (val.charAt(0) == val.charAt(val.length()-1) && val.charAt(0) == ';') {
		    System.out.print(val.substring(1, val.length()-1));
		} else {
		    System.out.print(stack.get(stack.size()-1-Integer.parseInt(val)));
		}
		if (program[line].length == 3) {
		    System.out.println();
		}
		line++;
		break;
	    case ";":
		line++;
		break;
	    case "PUSH":
		if (program[line].length <= 1) {
		    System.out.printf("Error! Not enough lines on %d", line);
		} else {
		    stack.add(Integer.parseInt(program[line][1]));
		}
		line++;
		break;
	    case "ADDTOP2":
		stack.add(stack.get(stack.size()-1) + stack.get(stack.size()-2));
		line++;
		break;
	    case "SUBTOP2":
		stack.add(stack.get(stack.size()-2) - stack.get(stack.size()-1));
		line++;
		break;
	    case "PRINTTOP":
		System.out.println(stack.get(stack.size()-1));
		line++;
		break;
	    /* This will be the hardest to do logic with.
	     * 
	     * We'll compare either the top or a specified thing in the stack,
	     * with another thing. The numbers to compare will probably be
	     * {TOP,'num',num}, where quotes means an actual integer, and
	     * no quotes means something in the stack. I'll just add three
	     * comparisons: <, >, and =. And the next argument will be an integer,
	     * which will be the number of lines that you want to be executed if true.
	     * 
	     * Example for reference:
	     * ;; if the number at the top of the stack is greater than 3, execute ;;
	     * ;;  the next 3 lines                                                ;;
	     * (IF 0 < '3' THEN 3)
	     */
	    case "IF":
		String arg1 = program[line][1];
		String arg2 = program[line][3];
		
		int intArg1;
		int intArg2;

		// I'm gonna kill myself.
		if (arg1.charAt(0) == '\'') {
		    intArg1 = Integer.parseInt(arg1.substring(1,2));
		} else {
		    intArg1 = stack.get(stack.size() - 1 - Integer.parseInt(arg1));
		}
		if (arg2.charAt(0) == '\'') {
		    intArg2 = Integer.parseInt(arg2.substring(1,2));
		} else {
		    intArg2 = stack.get(stack.size() - 1 - Integer.parseInt(arg2));
		}
		
		char compare = program[line][2].charAt(0);
		int linesToMove = Integer.parseInt(program[line][5]);
		switch (compare) {
		    case '>':
			if (!(intArg1 > intArg2))
			    line += linesToMove;
		    case '<':
			if (!(intArg1 < intArg2))
			    line += linesToMove;
		    case '=':
			if (!(intArg1 == intArg2))
			    line += linesToMove;
		}
		line++;
		break;
	    }
	}
	return 0;
    }

    public static void main(String[] args) throws FileNotFoundException {
	String[][] program = parseFile(args[0]);

	System.exit(executor(program));
    }
}
