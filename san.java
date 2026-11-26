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
    public static ArrayList<Integer> stack = new ArrayList<Integer>();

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

    public void exec(String[] line) {
	String arg = line[0];
	switch (arg) {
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
	case "
	}
    }
    public static int executor(String[][] program) {
      	int line = 0;
	while (line < program.length) {
	    String arg = program[line][0];
	    switch (arg) {
	    case "GOTO":
		line = Integer.parseInt(program[line][1])-1;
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
	    case "PRINTTOP":
		System.out.println(stack.get(stack.size()-1));
		line++;
		break;
	    default:
		exec(program[line][]);
	    }
	}
	return 0;
    }

    public static void main(String[] args) throws FileNotFoundException {
	String[][] program = parseFile(args[0]);

	System.exit(executor(program));
    }
}
