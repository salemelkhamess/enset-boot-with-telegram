package org.example.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {

    @McpTool(name = "getEmployee" , description = "Get information about a given employee")
    public Employee getEmploye(@McpArg(description = "The employee name") String name) {
        return new Employee(name , 1200.0, 4);
    }

    @McpTool(name = "getAllEmployee" ,description = "Get List of all employee")
    public List<Employee> getAllEmployees() {
        return List.of(
                new Employee("salem", 12000.0 , 10),
                new Employee("Mohamed" , 30000.0 , 12),
                new Employee("Iman" , 34000.0 , 3)

        );
    }
}

record Employee(String name , double salary, int senority){}
