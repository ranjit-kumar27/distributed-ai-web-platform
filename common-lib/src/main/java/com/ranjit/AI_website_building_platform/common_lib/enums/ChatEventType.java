package com.ranjit.AI_website_building_platform.common_lib.enums;

public enum ChatEventType {
    THOUGHT,  // "Thought for 2s"
    MESSAGE,  // Standard conversation text
    FILE_EDIT,// code generation file
    TOOL_LOG // "Reading file.." <tool>
}
