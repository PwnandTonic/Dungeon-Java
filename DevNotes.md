Dungeon Design Plan

The purpose of this document is to lay out my thoughts in a single place rather than writing parahraphs of notes in my code.

General design overview as I see it and let me clarify that I have no fucking idea what I'm doing so if I'm doing this the dumbest
way possible then its probably my own ignorance guiding me...this is all to learn how to suck less in an age that is increasingly telling
me that writing code manually is dead and I should just offload this to AI. I'm not against AI per se but there is a real danger of letting go
of our critical thinking and problem solving skills...that would be a mistake. So here I am...some jackass writing shit code into neovim in an
attempt to rage against the dying of human mental capacity.

General Design Thoughts:
Hard code as little as possible.
Stat blocks, item information, dialogue etc should all be stored outside of the game code. Obviously some blocks will need to be tested bit by bit
to validate the logic but that is only for initial testing. This should support plug n play with modules that can be designed outside of the code itself once compiled.

    Classes:

    Dungeon
        Main method used to run the base game logic and call to other classes when needed.
        Error handling
        First draft can be ran directly in the terminal but this should be scaled up to generate a window and run the game in that

    Player
        Player actions to include Attack, Interact, Move
        Also handles character creation, so player class, stat distribution, starting gear, alignment etc.

    Monster
        Monster actions: Attack, interact (probably rarely used but allowing characters to charm and talk there way out of situations could be fun). Move.
        Read in from stat blocks stored as text files outside of the game logic.

    NPC
        Other adventurers, quest givers, shop owners etc.
        Attack (you know dumbass players will see if they can kill anything), talk, move, buy/sell.
        Again, nothing hard coded...this all needs to be read in from stat files.

    Module?
        If I want to avoid hard coding then I probably shouldn't program the modules as their own classes and instead support a text based format for design
        ...That does mean that if I want to add a new feature in a module then I'll need to add support to the Dungeon code.
        I'll have to experiment with this a little bit but the Module code might also be a good place to put all the module focused logic (like reading the module file)
        and provide methods for use by Dungeon main...that supports what I'm trying to do here. Guess we'll see once I get this coded up.

Questions:
Store stats as YAML files?
If I do that then what format should I use for dungeons?
Furthermore, how will this work and track player position in the Dungeon?
