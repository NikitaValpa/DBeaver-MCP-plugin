package dev.astronauta.dbeaverMCP.server.tools;

import java.util.Map;

import dev.astronauta.dbeaverMCP.db.DBeaverBridge;

public final class DisconnectConnectionTool implements McpTool {

    @Override
    public String name() {
        return "disconnect_connection";
    }

    @Override
    public String description() {
        return "Disconnects an exposed DBeaver connection by id or name."
            + " DBeaver performs the disconnect asynchronously; a successful result means it was initiated.";
    }

    @Override
    public Map<String, Object> inputSchema() {
        return Schema.object()
            .property("connection", Schema.string("Connection id or name"))
            .required("connection")
            .build();
    }

    @Override
    public Object call(ToolArgs args) throws Exception {
        return DBeaverBridge.disconnectConnection(args.required("connection"));
    }
}
