package com.service.update;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class InjectService extends AccessibilityService {
    @Override public void onServiceConnected() { super.onServiceConnected(); }
    @Override public void onAccessibilityEvent(AccessibilityEvent event) {}
    @Override public void onInterrupt() {}
}