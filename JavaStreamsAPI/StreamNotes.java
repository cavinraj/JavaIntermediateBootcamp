package JavaStreamsAPI;

public class StreamNotes {
    
    /*
        The 3 Parts of Every Stream Pipeline
        Every Stream follows the exact same 3-step blueprint:

        1. The Source (.stream()): Puts the items from your List onto the conveyor belt, one by one.

        2. Intermediate Operations (.filter(), .map()): The workstations that process items as they move down the belt. You can chain as many as you want:

         .filter(lambda) — takes a yes/no (boolean) lambda. Only items that return true stay on the belt.

         .map(lambda) — transforms each item into something else (like "lambda" → "LAMBDA", or a Product → its price).

        3. The Terminal Operation (.toList(), .forEach(), .count()): Presses the "Start" button on the conveyor belt and produces the final result.

         .toList() gathers everything left on the belt into a brand-new List.

         .forEach(IO::println) runs a void action on each item (like printing it) and returns nothing.

         .count() returns a long telling you how many items survived to the end.

        3 Quick Rules to Remember:
        
        - Streams never change your original list: words stays completely untouched—.toList() creates a brand-new list.

        - Streams are "lazy": Nothing actually runs until you attach a Terminal Operation at the end. If you forget .toList() or .forEach(), Java won't even look at your data.

        - One-time use: Once a terminal operation runs, that stream is finished. To process the list again, just call .stream() again.
    */
}
