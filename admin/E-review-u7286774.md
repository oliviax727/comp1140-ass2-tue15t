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
 
The overall class and method structure appropriately describes both the state and behaviour of the die.

Appropriate non-static field `values` and `owner`, and the `static` fields appropriately include `final` as they are not modified. 

Specific decisions of great program decomposition include,

Using `assert` statement in `Die(char character)` constructor.

InvalidParameterException in tipTo
-> tipTo is public, rotate is private!!!
-> Naive approach would be to make rotate public

Modularity, uses rotate function in constructor "decoder"
isValidCharacter
Use of Direction and Player classes, integrates into the project well.


Using ordinal of enum creative for indexing directions. Maintains standard of other code.

#### Does it follow Java code conventions (for example, are methods and variables properly named), and is the style consistent throughout?

Java conventions are followed including the smart and proper use of access modifiers.
For example, by keeping the majoring of method private, the only way change a die is by tipping it.
This ensures that it is impossible for an invalid die to be accidentally created (e.g., 1s on all sides).
I really like how all die originate from either INITIAL_BLACK, INITIAL_WHITE, or INITIAL_ALL.
Hence, as long as these dice are right-handed and valid, all dice will be.


Variable and method names are clear and descriptive, using camelCase for multiple words and capitals for the constant initial dice, `INITIAL_BLACK`, `INITIAL_WHITE` and `INITIAL_ALL`.

The code style is generally of high quality. However, there are a handful of lines of code are over 80 characters.

One section of code where clarity could be improved is Part 1 of the `Die(char character)` constructor.
```
 int addOn = 2;
 int cropTop = (top > 3 ? 7 - top: top) - 1;
 if (state % 4 < cropTop) { addOn = 1; }
 else if (state % 4 >= 4 - cropTop) { addOn = 3; }

 int front = (state % 4) + addOn;
```
The code above is written in a short, but complex. 
It took me a while to understand what the code is doing.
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








