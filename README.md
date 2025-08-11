# ContextStoryTeller MCP

**Author:** Heriberto Daniel Sanchez Peña

## Overview

This Model Context Protocol (MCP) server provides comprehensive context management for storytelling applications. It's designed to help Large Language Models maintain consistency and coherence when working with complex narratives that might otherwise become diluted or lose important details over time.

## Purpose

When creating complex stories with multiple characters, locations, objects, and chapters, LLMs can sometimes lose track of previously established context, leading to inconsistencies or hallucinations that don't align with the story's foundation. This MCP server serves as a persistent memory system that allows LLMs to:

- Retrieve character information, backgrounds, and relationships
- Track object ownership and locations
- Maintain location hierarchies and events
- Store and access chapter summaries
- Keep consistent cross-references between all story elements

## About This Project

I, Heriberto Daniel Sanchez Peña, created the base structure for this MCP server because I fully understand how Model Context Protocols work and wanted to demonstrate that capability. This is my first MCP implementation, and while I designed the architecture and requirements, I leveraged AI tools (specifically GitHub Copilot) to handle the repetitive boilerplate code and implementation details.

I'm fully aware that there might be some code repetition in this implementation, but the primary objectives here were to:
1. **Focus on MCP functionality** and demonstrate comprehensive understanding of the protocol
2. **Show how AI tools can be used effectively** to accelerate development while maintaining architectural control
3. **Demonstrate the ability to create MCPs using Spring AI** - proving that I can build complete MCP servers with the Spring ecosystem

This project showcases how modern developers can use AI assistance to be more efficient while still maintaining full comprehension and control over their codebase, specifically in the context of building sophisticated MCP servers with Spring AI framework.

## Features

### 🎭 Character Management
- Create, update, and retrieve character profiles
- Track character relationships, skills, and memories
- Manage character inventories through object relationships
- Store detailed physical and psychological characteristics

### 🏺 Object System
- Create and manage story objects with powers and descriptions
- Track object ownership and discovery locations
- Link objects to characters and places
- Search objects by owner or location

### 🗺️ Location Hierarchy
- Manage main locations with detailed descriptions
- Support for sub-locations (e.g., rooms within a building)
- Track important events that occurred in each location
- Monitor character presence in specific locations

### 📚 Chapter Summaries
- Store comprehensive chapter summaries
- Track key plot points and important events
- Record consequences and participating actors
- Link chapters to specific locations

## Technical Architecture

### Stack
- **Backend:** Spring Boot with Spring AI
- **Database:** MongoDB (using Spring Data MongoDB)
- **Protocol:** Model Context Protocol (MCP)
- **Language:** Java 17+

### Entity Relationships
```
Character (1) ←→ (N) Objects
Character (N) ←→ (N) Locations (through SubLocations)
Location (1) ←→ (N) SubLocations
Location (1) ←→ (N) Chapter Summaries
Character (N) ←→ (N) Chapter Summaries (as actors)
Objects (N) ←→ (1) Location (discovery location)
```

### Available Tools

#### Character Tools
- `createCharacter` - Create new characters with full profiles
- `getAllCharacters` - Retrieve all characters
- `getCharacterByName` - Find character by name
- `updateCharacter` - Update character information
- `getCharacterObjectsCount` - Count objects owned by character

#### Object Tools
- `createObjeto` - Create new objects
- `getAllObjetos` - Retrieve all objects
- `getObjetoByName` - Find object by name
- `getObjetoById` - Get object details by ID
- `getObjetosByOwner` - List objects owned by character
- `getObjetosByLocation` - List objects found in location
- `updateObjeto` - Update object information
- `deleteObjeto` - Remove objects
- `countObjetosByOwner` - Count objects per owner

#### Location Tools
- `createLugar` - Create locations with sub-locations
- `getAllLugares` - Retrieve all locations
- `getLugarById` - Get detailed location information
- `getLugaresByPersonaje` - Find locations where character is/was
- `updateLugar` - Update location details
- `deleteLugar` - Remove locations
- `getPersonajeLocations` - Count locations per character
- `getSubLugarInfo` - Get sub-location details

#### Summary Tools
- `createResumen` - Create chapter summaries
- `getAllResumenes` - Retrieve all summaries
- `getResumenById` - Get summary details
- `getResumenesByLocation` - Summaries by location
- `getResumenesByActor` - Summaries by participating character
- `updateResumen` - Update summaries
- `deleteResumen` - Remove summaries
- `getChapterSummaryByActor` - Count character participations
- `getChapterSummaryByLocation` - Count events by location

## Setup & Installation

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MongoDB instance
- Spring Boot 3.0+

### Configuration
1. Clone this repository
2. Configure MongoDB connection in `application.properties`
3. Build the project: `mvn clean install`
4. Run the application: `mvn spring-boot:run`

### MongoDB Configuration
```properties
spring.data.mongodb.host=localhost
spring.data.mongodb.port=27017
spring.data.mongodb.database=contextstoryteller
```

## Usage Example

This MCP server allows LLMs to maintain story consistency by providing persistent context. For example:

```
LLM: "Tell me about John's sword"
MCP: Retrieves object "Excalibur" owned by character "John", found in "Ancient Cave", with power "Light Magic"

LLM: "Where has John been?"
MCP: Lists all locations where John is recorded, including sub-locations and events

LLM: "What happened in Chapter 5?"
MCP: Returns summary with key events, consequences, participating actors, and location
```

## Contributing

This project serves as a demonstration of MCP capabilities and AI-assisted development. While it's primarily educational, contributions that improve the MCP functionality or add new story management features are welcome.

## License

GNU General Public License v3.0

**Heriberto Daniel Sanchez Peña**  

---

*This project demonstrates the effective use of AI tools for accelerating development while maintaining architectural understanding and control over the final implementation.*
