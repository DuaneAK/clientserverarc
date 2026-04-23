w1887190 Duane Abbia-Kwakye

Overview: This RESTful API can manage several rooms, and the diverse array of Sensors (e.g., CO2 monitors, occupancy trackers, smart lighting controllers) contained 
within them.
Using JAX-RS it can implement resource nesting and error-handling. It has three primary entities that represent the core pillars rooms, 
sensors and sensor readings.

How to build and launch the server:
Download the project files (ideally, it should be in a folder called SmartCampusProject). Open the project in an IDE, clean and build the project and then start running a
Apache Tomcat or Tom EE server (you may need to enter new credentials to start it; it's recommended not to run the shutdown port at 8005).

Coursework question answers:
Question 1.1:
By default, a JAX-RS resource class is instantiated as a new instance for every incoming request. For example, using Postman, you can send a GET request to a network 
(e.g., Apache Tomcat) The JAX-RS Runtime framework will match the request with the corresponding path, verb and produces. It gets the payload, whether it's plain
text or in JSON- deserialised/bindes it, serialises it back, and then JAX-RS generates a response, e.g., status code 200. The corresponding data is sent to and displayed by the postman(the client).

Question 1.2:
HATEOAS is often used in RESTful design as it gives an API a navigatable and self-describing system and allows a server to link actions to tell a client what to do next. without
it you would have to refer to external documentation to understand where the endpoints exist, what actions are possible, etc., using this instead of static documentation allows
developers to version easier as you can change features without breaking a client if you maintain the links, and no longer need to constantly refer to documentation.

Question 2.1:
Responses will be small, which uses lower network bandwidth as it uses less data to serialise(response time will be faster) and allows clients to only get the rooms in a list
you need. Returning a full object will give you everything you need in one response. You'll get better performance this way than using many small requests. However, if the
full object requests are too large, you'll use significantly more bandwidth than using only IDs, and run the risk of receiving data client will not use.

Question 2.2:
Delete requests are idempotent, meaning that performing the same delete request several times will give you the same outcome to a server, but NOT always the same status code.
For example, if a client sends "DELETE /rooms/101" where room 101 exists, the server will delete it and send back status: 204 (no content). If the client sends it more times
the server won't delete anything, but could respond with status: 404 (not found). Idempotent is only about state and not status codes.

Question 3.1:
@Consumes (MediaType.APPLICATION_JSON) will restrict input formats to JSON. Trying to input something like text/pain or any other format type will result in status: 415 (unsupported media type).
JAX-RS handles the mismatch automatically.

Question 3.2:
Query parameter filtering is superior as it will read of a collection and not a different resource. Query parameter refines only the result. e.g., Get /api/vl/sensors?type=CO2 will 
give you a sensors collection that's filtered by the CO2 reading, while api/vl/sensors/type/CO2 looks like a different resource hierarchy.

Question 4.1:
Sub-Resource Locator pattern allows you to make a large API that's easier to understand and modify by separating classes into one resource concept. These resource classes can
be tested in isolation and can prevent developers from reusing large amounts of code, improving overall maintainability.

Question 5.2:
422 is more accurate in this case, as it can specify that a request's syntax is valid but incorrect semantically (JSON is valid but is missing details in its payload). 
whereas 404 could only tell you that the resource identified by the URI does not exist. It communicates that the issue lies in the payload’s data, not the URI.

Question 5.4:
Internal Java Stack Traces could leak implementation details(how your application is structured, what technologies it uses, and where things failed), which can be used by external API
consumers to better understand and exploit a system. i.e., stack traces reveal things like "java.lang.NumberFormatException: For input string: "text text" " which might reveal
where exactly the input failed, expected data types, and validation gaps.

Question 5.5:
It's advantageous as it affects maintainability and consistency by reducing code reuse, as one implementation can be applied globally. It intercepts all incoming and outgoing
requests and responses, which means you can log HTTP method, URI, headers, response status and execution time across the whole API.
