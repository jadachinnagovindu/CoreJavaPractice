package com.collections.list;

public class Bug {
	int bugId;
	String bugName;
	String priority;

	public Bug(int bugId, String bugName, String priority) {
		this.bugId = bugId;
		this.bugName = bugName;
		this.priority = priority;
	}

	@Override
	public String toString() {
		return "Bug [bugId=" + bugId + ", bugName=" + bugName + ", priority=" + priority + "]";
	}

}
