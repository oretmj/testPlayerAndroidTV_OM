# Dailymotion TV Compose Feed

An Android TV application built with **Jetpack Compose for TV** and the **Dailymotion Native TV SDK**.
It features a 65/35 split-screen video feed with comments, smooth remote navigation, and error handling.

## Author Thumbnail
The solution chosen for the author thumbnail was a circle with the initial of the author as a placeholder. 
The structure for images was developed, but no further implementation for the recovery of the images 
asynchronously was done because it was considered too far away from the scope of the task. The placeholder 
is used to avoid a blank space in the UI, and is considered a good solution from which it can be improved 
in the future. It sets the bases for the technical and design improvements that can be made in the future, 
setting the direction of those decisions. 

## Limitations and improvements
- Even though the sdk and the player were implemented inside the composable view, the player always threw 
an error, the invalid player id error. I wasn't able to find a solution and properly test the player. 
I kept moving forward with the other elements, trying to manage at the same time the logic for the VideoListener 
and the refresh of the video content. Because of the lack of time and the late hour at which I was doing 
the task, I decided not to contact support and keep moving forward. I would hope that my solution would 
work with a valid player id.
- Also, the architecture of the app is what I would like to improve. It follows a correct structure of 
presentation, data, and domain, but in a larger scope and with more features, I would divide each of those 
features into modules and have a more robust architecture with a better separation of concerns. Something 
more feature-oriented, allowing an independently testable and maintainable codebase.

## Cross-platform reasoning:
My knowledge on iOS development is limited, but still I'm tempted to say that a similar architecture could
be followed. The division of responsibilities can be a lot similar to what has been done here, but some 
elements are going to be different, like the focus management and the sdk integration that may be really 
different depending on the sdk. The advantage of following a similar architecture is that the apps evolve 
and behave as similarly as possible, and would facilitate the work of the developer if this one is responsible 
for both platforms.

Also this would open the door to a multiplatform solution, like KMP, allowing one code base with swappable 
players sdk. 