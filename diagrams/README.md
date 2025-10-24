# SOLID Principles - PlantUML Diagrams

This folder contains PlantUML diagrams for all SOLID principles.

## Files

1. **SRP_diagram.puml** - Single Responsibility Principle
2. **OCP_diagram.puml** - Open/Closed Principle
3. **LSP_diagram.puml** - Liskov Substitution Principle
4. **ISP_diagram.puml** - Interface Segregation Principle
5. **DIP_diagram.puml** - Dependency Inversion Principle
6. **SOLID_Overview.puml** - All principles summary

## How to Use

### Option 1: Online PlantUML Editor
1. Go to http://www.plantuml.com/plantuml/uml/
2. Copy the content of any `.puml` file
3. Paste it into the editor
4. The diagram will be generated automatically
5. You can download as PNG, SVG, or other formats

### Option 2: VS Code Extension
1. Install "PlantUML" extension in VS Code
2. Open any `.puml` file
3. Press `Alt+D` to preview the diagram

### Option 3: IntelliJ IDEA / Eclipse
1. Install PlantUML plugin
2. Open any `.puml` file
3. Right-click and select "Show PlantUML Diagram"

### Option 4: Convert to Image (Command Line)
```bash
# Install PlantUML first
java -jar plantuml.jar SRP_diagram.puml
```

## For draw.io (diagrams.net)

PlantUML files cannot be directly imported into draw.io. You need to:

1. Generate PNG or SVG from PlantUML (using any method above)
2. Import the image into draw.io
3. Or recreate the diagrams manually in draw.io using the `.puml` files as reference

## Note

Each diagram shows:
- **Before**: The code with SOLID principle violation
- **After**: The refactored code following the principle
- **Annotations**: Explaining the key differences and benefits

