package smartlibrarymanagementsystem;

import java.util.Stack;

// Simple invoker that runs commands and supports undo
public class K2557703_CommandExecutor {

    // Stack to hold commands for undoing
    private Stack<K2557703_Command> undoStack = new Stack<>();

    // Method to execute the given command and add it to the undo stack
    public void executeCommand(K2557703_Command command) {
        command.execute(); // Execute the command
        undoStack.push(command); // Push the command onto the undo stack for later undoing
    }

    // Method to undo the last executed command
    public void undoLast() {
        // Check if the undo stack is empty
        if (undoStack.isEmpty()) {
            System.out.println("\nNo actions to undo. Please perform an action first."); // No actions to undo
        } else {
            K2557703_Command lastCommand = undoStack.pop(); // Pop the last command from the stack
            lastCommand.undo();  // Undo the last command

            // Print specific message based on the command type
            if (lastCommand instanceof K2557703_BorrowCommand) {
            } else if (lastCommand instanceof K2557703_ReturnCommand) {
            } else if (lastCommand instanceof K2557703_ReserveCommand) {
            
            }
        }
    }
}

