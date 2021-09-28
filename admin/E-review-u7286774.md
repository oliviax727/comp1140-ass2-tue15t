## Code Review

**Reviewed by:** Zack Noyes, u6867384

**Reviewing code written by:** Andrew Kerr, u7286774

**Component:** `State.getLegalSteps`, and it's private helper functions `State.addLegalStepsFromLoc` and `State.addLegalStepsOfType`.

### Comments

#### What are the best features of this code?

- The code is very well documented, as I mention in the documentation section.
- The code is also very well abstracted, making it clear what the purpose of the code is and how this is achieved through the various methods. This is discussed in further detail below.
- Generating a set of legal moves is a difficult computation, and I believe the way Andrew has done this is as efficient as possible. I cannot think of any way of doing this computation without looping through all the locations on the board and testing each direction for each step type.
- The code is also well-integrated with the rest of the program. It uses existing classes and methods to minimise the amount of code in these functions. It is clear from reading this code that Andrew has an excellent grasp of the code base and its functionality as a whole.

#### Is the code well-documented?

The code is extensively documented with both JavaDoc annotations for each of the methods and explanatory comments inside each of the methods. The explanatory comments are well written; they describe the purpose of the code rather than what the code does.

Furthermore, in the `addLegalStepsFromLoc` method, the documentation is very useful. It is very clear from both internal comments and JavaDoc what conditions are checked. Furthermore, numbering is used to link these the JavaDoc comments to the internal comments. 

#### Is the program decomposition (class and method structure) appropriate?

Abstraction is very well-utilised.
- The top-level `getLegalSteps` method has minimal functionality and calls `addLegalStepsFromLoc`, reducing duplicate code.
- Similarly, the `addLegalStepsOfType` method reduces duplicate code in `addLegalStepsFromLoc`, as it implements the common functionality associated with both step types (`TIP` and `JUMP`).
- Both these abstractions also help to make the code more meaningful. It is clear what each method achieves, and each method implements a single logical task.

#### Does it follow Java code conventions (for example, are methods and variables properly named), and is the style consistent throughout?

Variables and methods are well-named and descriptive. For the most part, the code follows appropriate Java conventions, such as access modifiers being used correctly. I have some small general comments on specific aspects of the code.

- I've notice that a `HashSet` is used to store the steps. For this use case, I believe it might be more efficient to use an `ArrayList` because we are only appending single elements which are guaranteed not to be duplicates. This would also make it slightly faster to iterate through, which I believe is the most likely use case of this function.
- The methods pass a set as a parameter which is modified, instead of using an explicit return value. I personally dislike this design pattern as it can obfuscate data flow through the application, but it is quite common (and in this case, there are no issues with it regarding performance because only a reference is passed) and so a very reasonable implementation.
- Some lines of code are long (over 80 characters).
- In `addLegalStepsOfType`, the expression `Direction.stepDirections(board.getPieceAt(startLoc).owner)` is very long and should probably not be included direction in a `for` loop expression. I would bring this out into one or more lines before the loop to increase the code clarity.
- I also have some comments on the error handling used in `addLegalStepsOfType`:
    - The whole body of the `for` loop is written as a `try`-`catch` statement. I would change this so that only the functionality where we want to catch the error is included in the `try` statement. This means that we avoid catching errors which were not expected by reducing the scope of where errors can be thrown from.
    - Further to this, the `catch` block should also check that the error message is what we expected. In the case that the error is not what we expected, it should be re-thrown rather than ignored.

#### If you suspect an error in the code, suggest a particular situation in which the program will not function correctly.

I do not suspect any errors in the code.