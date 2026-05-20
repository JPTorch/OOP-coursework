# CS1OP Report

**Module Code:** *CS1OP*

**Assignment Report Title**: *Text game incorporating design patterns, testing and report*

**Student Number**: *34015821*

**Actual hrs spend for the assignment**: *40 hrs*

**AI tools used**: *Microsoft Copilot*

**Repository Link**: *https://csgitlab.reading.ac.uk/zc015821/cs1op-textgame*

---

## Introduction
The project involved creating a text-based game in the Java programming language. The aim was to create an interactive experience with a clear goal, supported by at least three interactive elements, such as puzzles, combat or exploration. The game had to run through a simple text-based interface, which could either be visual or through the terminal, and had to handle user input safely, ensuring that invalid input did not cause the game to unexpectedly crash. 

During the development process, the project also required the use of JUnit testing to ensure that the game worked as expected, particularly with input handling and core game logic. This report outlines the development of the game I created, the use of AI tool, the application of the design patterns and the ethical and legal considerations encountered during this project.

---

## Analysis of AI Support in Software Development 
#### How AI tools were used:
During the project, I used AI tools (primarily Microsoft Copilot) to support my development process. Instead of copying and pasting responses directly into my code, I decided to use the suggestions as guidance and re-typed them so that I could understand the reasoning behind the code. For example, when implementing the required design patterns, I asked the AI for help in understanding how to structure the Observer design pattern, which I used to create the inventory system. This approach allowed me to learn from examples given, but also ensured that the final implementation was fully understood and written by me.

#### Benefits of using AI tools:
One of the main benefits of using AI tools was the ability to research and learn efficiently. While it is possible to search online for guidance on how to program a particular feature, the amount of information provided can be overwhelming and time-consuming to filter through. AI tools can help by summarising these relevant sources into clear and readable explanations and showing example code. As mentioned in the previous paragraph, reading the structure of the suggested code and re-typing it helped me understand why certain approaches were used and how these approaches could be applied within my own project.

#### Challenges and limitations:
One of the main challenges of AI tools is that they can sometimes produce incorrect code. This can become a problem if the user copies and pastes the response without understanding it. If these mistakes are not identified and corrected by the user, the AI may continue to generate similar incorrect solutions to this problem, increasing the risk of relying on incorrect code.

#### Overall impact on learning and development:
Using AI tools improved my confidence when approaching concepts that I am not familiar with. For example, like what I mentioned prior, I used AI tools to help with the Observer design pattern. Also, using these AI tools helped me learn faster due to reducing the time spent looking at long articles and forum posts. Not only did it give me code to use, but also helped me understand how that code works and how I could implement this code within other parts of the program or could help for future projects, which need this type of code. As this is a solo project, by having these AI tools felt like having a guide where the AI tools that gave me feedback and helped me understand where I went wrong. The AI could go wrong and has gone wrong, so by using these AI tools, I can try to critique the AI and learn from their mistakes within my program. Overall, it was a great tool, but learning from this process, I would rather program projects myself and only use these AI tools to help with learning and understanding code that I do not understand.

---

## Analysis of Software Patterns in the Project
#### How the patterns were used:
In this project, I used three design patterns. These were: 
- Observer
- Factory
- Singleton

Firstly, the Observer design pattern was used for the inventory system. I did this so I could notify the player if the inventory was changed in anyway. For example, the player could have picked up another item and by notifying the player of this change, they can know that this has happened and what item was picked up. I did not want to display which item was added or removed separately so this way made it easier to notify the player through both adding and removing items.

Secondly, the Factory design pattern was used a lot across my project. It was first used for the screen system. I wanted to easily create different screens and display them so I made a Factory system where I have a screen interface and each screen uses this interface and when I want to display a certain screen, I will change the current screen to the one that I want to display. It was secondly used for the enemy, where I could have different behaviours that the enemy could have. There were two behaviours, which were aggressive and defensive and there was a random chance that those behaviours would be acted out depending on which one is more likely. It was last used for the item system. Similar to the enemy system, where they have different behaviours, I wanted an item system where there are different types. I did three item types, which were weapon, defense, healing. These can be collected and used in battle against enemies.

Thirdly, the Singleton design pattern was used for the map system. This is because the game should only use one map instance. Also, it would help prevent any accidental creation of multiple maps, which could cause inconsistent game state. Using the `get_instance()` function on the map class ensured that all parts of the game referred to the same shared map. Even though, I did not end up using the map instance more than once, the pattern ensured consistency and avoided any possible bugs.

#### Benefits of using software patterns:
These software patterns helped with improving the organisation and structure of the code. I could easily see where each part of the code is so that I can either use it somewhere else or edit it. Also, these software patterns made it easier to extend certain parts without rewriting the logic. For example, I could add more item types, more enemy behaviours, etc., using the system that I have programmed. These design patterns encouraged me to separate different parts of code into different classes. Then each of these different classes would have a clear responsibility.

#### Challenges and limitations:
Like what I mentioned prior, I did use AI tools to help with the Observer design pattern and I also did lots of research on how to do the others as well. This was an issue because it wasted time during the project, just to figure out how these design patterns work and how I could implement them. Also, as this is supposed to be a small project, most of the design patterns were not needed and just added unnecessary complexity to the project. For example, I used the Singleton design pattern for the map system, but only used the `get_instance()` function once because I did not need to use it more than once. Also, for a while, I was struggling to think what could use this design pattern due to this being a smaller project. Adding onto my previous point, I also, did not want to risk over-engineering simple features. Like, I did not want to add a design pattern to a feature that does not really need it. This can make the project more complex than it needs to be.

#### Overall impact on the project:
Overall, using these patterns enabled me to make the final codebase cleaner and more maintainable. Also, it helped improve my understanding of object-oriented design which could be used in future projects that I may do. Even though, in some parts, it added complexity, it allowed me to understand how to use these patterns if I do ever need to use them in the future.

---

## Ethical and Legal Considerations
#### Ethical concerns related to AI tools:
There are many ethical concerns related to AI tools, which are over-reliance, incorrect or misleading generation, hidden biases and assumptions behind AI suggestions, and transparency.

Over-reliance can cause people to accept AI responses without questioning them. This can reduce human agency and independent decision-making. This can also make people believe anything whether it is right or wrong. Adding onto this, AI responses can be incorrect or misleading. If people are in the stage of using AI too much, this can cause them to enter incorrect code, which could break their system. And if they did this consistently then they would not know where the error could be, as most of their code was generated by these AI tools. Not only could these suggestions be incorrect or misleading, but they could be generated based on hidden biases or assumptions. These generated responses could influence people's decisions without them even knowing it. If the AI is not transparent about its responses, then the user would not only agree with what has been said, but they would not know why the AI gave that suggestion. 

#### Data handling and privacy:
During any project, people should think about how they handle and secure data. There are many ways to make sure that they do this, which are: making sure that the program does not collect personal data, making sure that tests do not include personal information, avoid pasting sensitive data into AI tools and being aware of GDPR principles. 

If the program does not need to collect any personal data, then you should not collect it. This is because it could risk the chance of something going wrong, for example, that data could be found by hackers and used maliciously. The test data should be fake or anonymised. This is because if someone does get access to these tests then they would not be able to see any real information. Only use AI as an external service. This means that you should only share information when it is safe to do so. Following GDPR principles is an important practice. Some GDPR principles are: transparency, user rights, and lawful processing. By following these principles, the user using these programs can know that they are safe and could mean that you are trusted for future projects.

#### Broader ethical and legal implications:
There are lots of ethical and legal implications around the use of AI. As AI's are trained on lots of data, there is a chance that the AI is trained on copyrighted material. As you may just copy and paste the output and not question it, it may cause you to be sued for something you did not know about. To ensure that this does not happen, you should check the content online to see if it is copyrighted before you just paste it into your work. Even though, yes, the AI, in this situation has messed up, but it would be your responsibility to ensure that nothing happens to you when using this AI.

---

## Conclusion
During this project, I learnt about different design patterns and how I would use them within a project. The design patterns that I used within the project were: Observer, Singleton and Factory. Even though some of the design patterns used within the project were not needed, for example, Singleton was used for the map system even though I did not have multiple instances, I still learnt about how I could use it in the future, if needed. I also learnt how to use AI responsibly, where I should not just copy and paste, but learn from what the AI told me, for example, I retyped what the AI told me for the Observer design pattern. I would say that AI is a great tool, but for helping aid programming instead of replacing the programmer. If I could do this project again, I would actually think about the structure of the entire game first so that I know what feature could use particular design patterns, instead of using design patterns for features that do not need that design pattern.

---