## Code Review

Reviewed by: Andrew Kerr, u7286774

Reviewing code written by: Olivia Walters, u7280249

Component: The `comp1100.ass2.model.Die` class.

### Comments 

Besides minor modifications by Zack and I, the `Die` class was both designed and written by Olivia.

#### What are the best features of this code?

Encoding, decoding, and rotating the dice is a difficult task to do efficiently and free of bugs. 
Olivia succeeded in creating all these aspects with clear, short and efficient code.

I really like how the constructor works, as it does not list 24 different cases, which would risk introducing bugs.
Instead, Olivia creatively decodes a die string by starting with an initial die, then rotating it to the correct position.
This approach makes the code both short (relative to other approaches), and very easy to understand.

I also admire the modularity and carefully considered use of access modifiers, as discussed later.

#### Is the code well-documented?

The `Die` class is well-documented, featuring JavaDoc annotations and tags for parameters, return values and authorship. Both the methods and fields feature descriptive comments of what they are for. Methods such as the `Die(char character)` constructor feature explanatory comments what each part of the code is responsible for. 

There could have been more comments for the `Die(char character)` decoder and the `toEncoding()` encoding function,
to describe the die orientation encoding rules given in the specifications. 

It would always be useful to add a comment to the `permutations` field that states the meaning of the row `i`, column `j` and the element `permutation[i][j]` of the 'matrix'.

Additionally, in the `addLegalStepsFromLoc` method, the documentation is very useful. It is very clear from both internal comments and JavaDoc what conditions are checked. Furthermore, numbering is used to link these the JavaDoc comments to the internal comments.

#### Is the program decomposition (class and method structure) appropriate?
 
The overall class and method structure appropriately describes both the state and behaviour of the die in the game. 
It has a modular and considered design.
Appropriate non-static field `values` and `owner`, and the `static` fields appropriately include `final` as they are not modified. 
The decoding of the string encodings are done in a constructor, while decoding is an instance method `toEncoding()`. 
The naming of the `toEncoding()` method is consistent with the structure of the rest of the project.

Other great decisions include,

- `Die(char character)` makes use of many other methods in the class to avoid repeating similar code.
  - The constructor uses the `isValidCharacter` function to check that the orientation character is valid.
  - It utilises the `rotate` method is to position the die.
  - The `getValueAt` method is used to check the die is orientation correctly in Part 2.
  
- The careful use of `assert` statements and `InvalidParameterException` when invalid input is given.
    For example, `rotate` and `tipTo` effectively do the same job, however `tipTo` is public and throws and throws an exception for `UP` and `DOWN`, since you cannot rotate a die about the vertical axis in the game.
    In contrast, `rotate` is private, and allowed rotating around the vertical axis, as done in line 124 of `Die.java`.
    Naive approach would make `rotate` public, which allow dice to be rotated illegally.
    This shows the detail and care that Olivia has put into the composition of the program.
  
- The code makes good use of methods and the Direction and Player classes to improve how the class integrates with the rest of the project.
    For example, matching the indices associated with the `Direction`s with the standard order of the directions in `Direction.java` was smart, allowed the code for `getValueAt(Direction dir)` to simply be,
    ```
    return values[dir.ordinal()];
    ```

#### Does it follow Java code conventions (for example, are methods and variables properly named), and is the style consistent throughout?

Java conventions are followed throughout the code, including good naming, indentation, access modifiers, declarations, and whitespace. 

Variable and method names are clear and descriptive, using camelCase for multiple words and capitals for the constant initial dice, `INITIAL_BLACK`, `INITIAL_WHITE` and `INITIAL_ALL`.

Olivia's considered use of access modifiers helps minimise the risk of bugs elsewhere in the project.
For example, by keeping the majority of methods `private`, the only way change a die is by tipping it.
This ensures that it is impossible for an invalid die to be accidentally created (e.g., 1s on all sides).
I really like how all die originate from either `INITIAL_BLACK`, `INITIAL_WHITE`, or `INITIAL_ALL`.
Hence, as long as these dice are right-handed and valid, all a possible `Die` will also be.

The code style is generally of high quality. However, there are a handful of lines of code are over 80 characters.

One section where code clarity could be improved is Part 1 of the `Die(char character)` constructor.
```
 int addOn = 2;
 int cropTop = (top > 3 ? 7 - top: top) - 1;
 if (state % 4 < cropTop) { addOn = 1; }
 else if (state % 4 >= 4 - cropTop) { addOn = 3; }

 int front = (state % 4) + addOn;
```
The code above is written in a short, but complex way. 
It took me a while to understand what this code was doing.
The purpose of this section of code is to find the digit on the north face of the die. 
An alternative implementation for finding `front` would be to use a list.
```
 List<Integer> remaining = new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
 remaining.remove((Integer) top);
 remaining.remove((Integer) (7-top));
 int front = remaining.get(state % 4);
```
Although the alternative implementation is longer than the current code, this approach may be easier to understand.

#### If you suspect an error in the code, suggest a particular situation in which the program will not function correctly.

I could not find any errors or bugs in the `Die` class








