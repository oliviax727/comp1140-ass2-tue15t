## Code Review

Reviewed by: Olivia Walters, u7280249

Reviewing code written by: Zack Noyes, u6867384

Component:
- comp1100.ass2.model.State.isWellFormed (State.java 196-213)
- comp1100.ass2.model.State.isValid (State.java 273-301)

### Comments 

There are two functions that will be reviewed (as isValid is not 20 lines, removing whitespace):
- isValid ensures that a provided state encoding string is valid i.e. can be translated into object code without errors or loosing information.
- isWellFormed is a sub-task of isValid that ensures that the encoding represents a state.

These two functions were written as part of D2C.

#### What are the best features of the code? And is it well documented?

isWellFormed is written in most efficient way, checking all edge cases and separating each by comments explaining the if conditions. It is effectively written to be highly readable and rigorous in every case, delegating die/character validation to two helper functions.

isValid is written in a similar manner, with clear commenting and whitespace to aid in understanding and readability. Stating all the necessary conditions involved.

A great feature is also that it takes advantage of the Board class, which makes its operation more efficient and easier to check for clashes.

The Javadoc notation also makes this coding well-documented, and identifier names are clear to their purpose.

#### Is the program decomposition appropriate?

isWellFormed performed with only one task, this task was simple enough that it did not need significant help, except for checking the validity of the front character and each die/location's well-formed nature.

isValid is supposed to be a higher-level function, being called directly by the specified task. The method, thus, should call a series of other methods and perform one task per subroutine. Technically speaking, we could put a majority of the code into a separate function to keep it on task, however lines 279-298 require the assumption that the string is already well-formed, and such tasks are not needed to delegate.

Having both functions in the State class and being called by the Cublino class makes sure that the inner complexity of the code hidden and encapsulated, as they are not of concern to those at a much higher-level.

#### Does it follow consistent Java conventions/styling?

The code certainly follows Java conventions, perhaps curly brackets could be used a bit more, especially with the for loop in isWellFormed. There is certainly a little too much whitespace, in line 274 and 283.

#### Are there errors/problems?

I'm concerned with how the allowed string length varies based on game type. Cublino Pur doesn't allow for smaller strings, but I can't see where it is accounted for. However, both functions certainly appear as if there is no error.