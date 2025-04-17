package testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.stmt.TryStmt;

public class AutoGrader {

	// Test if the code correctly implements finally block statements
	public boolean testFinallyBlock(String filePath) throws IOException {
		System.out.println("Starting testFinallyBlock with file: " + filePath);

		File participantFile = new File(filePath); // Path to participant's file
		if (!participantFile.exists()) {
			System.out.println("File does not exist at path: " + filePath);
			return false;
		}

		FileInputStream fileInputStream = new FileInputStream(participantFile);
		JavaParser javaParser = new JavaParser();
		CompilationUnit cu;
		try {
			cu = javaParser.parse(fileInputStream).getResult()
					.orElseThrow(() -> new IOException("Failed to parse the Java file"));
		} catch (IOException e) {
			System.out.println("Error parsing the file: " + e.getMessage());
			throw e;
		}

		System.out.println("Parsed the Java file successfully.");

		// Flags to check presence and correct usage of try-catch-finally blocks
		boolean hasMainMethod = false;
		int finallyBlockCount = 0; // Counter to track the number of finally blocks

		// Check for method declarations
		for (MethodDeclaration method : cu.findAll(MethodDeclaration.class)) {
			String methodName = method.getNameAsString();
			// Check for the presence of the main method
			if (methodName.equals("main")) {
				hasMainMethod = true;
			}
		}

		// Check for presence of try-catch-finally blocks
		for (TryStmt tryStmt : cu.findAll(TryStmt.class)) {
			if (tryStmt.getFinallyBlock().isPresent()) {
				finallyBlockCount++;
			}
		}

		// Log method presence and try-catch-finally usage
		System.out.println("Method 'main' is " + (hasMainMethod ? "present" : "NOT present"));
		System.out.println("Finally block count: " + finallyBlockCount);

		// Final result - both finally blocks should be present
		boolean result = hasMainMethod && finallyBlockCount == 2; // Check for exactly two finally blocks

		System.out.println("Test result: " + result);
		return result;
	}
}
