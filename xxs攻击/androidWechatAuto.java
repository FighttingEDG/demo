package com.example.wechatbot;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.Intent;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class MyAccessibilityService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        String packageName = event.getPackageName() != null ? event.getPackageName().toString() : "";

        if (packageName.equals("com.tencent.mm")) {
            performWechatActions();
        }
    }

    private void performWechatActions() {
        // 1. 查找“文件传输助手”
        AccessibilityNodeInfo rootNode = getRootInActiveWindow();
        if (rootNode == null) return;

        AccessibilityNodeInfo assistantNode = findNodeByText(rootNode, "文件传输助手");
        if (assistantNode != null) {
            assistantNode.performAction(AccessibilityNodeInfo.ACTION_CLICK);
        }

        // 2. 等待界面切换，查找输入框并发送消息
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        rootNode = getRootInActiveWindow();
        if (rootNode != null) {
            AccessibilityNodeInfo inputNode = findNodeByClass(rootNode, "android.widget.EditText");
            if (inputNode != null) {
                inputNode.performAction(AccessibilityNodeInfo.ACTION_FOCUS);
                inputNode.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, createTextArgs("你好"));

                // 点击发送按钮
                AccessibilityNodeInfo sendButton = findNodeByText(rootNode, "发送");
                if (sendButton != null) {
                    sendButton.performAction(AccessibilityNodeInfo.ACTION_CLICK);
                }
            }
        }
    }

    private AccessibilityNodeInfo findNodeByText(AccessibilityNodeInfo root, String text) {
        for (int i = 0; i < root.getChildCount(); i++) {
            AccessibilityNodeInfo node = root.getChild(i);
            if (node != null) {
                if (node.getText() != null && node.getText().toString().contains(text)) {
                    return node;
                }
                AccessibilityNodeInfo found = findNodeByText(node, text);
                if (found != null) return found;
            }
        }
        return null;
    }

    private AccessibilityNodeInfo findNodeByClass(AccessibilityNodeInfo root, String className) {
        for (int i = 0; i < root.getChildCount(); i++) {
            AccessibilityNodeInfo node = root.getChild(i);
            if (node != null) {
                if (node.getClassName().toString().equals(className)) {
                    return node;
                }
                AccessibilityNodeInfo found = findNodeByClass(node, className);
                if (found != null) return found;
            }
        }
        return null;
    }

    private Bundle createTextArgs(String text) {
        Bundle args = new Bundle();
        args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text);
        return args;
    }

    @Override
    public void onInterrupt() {
    }
}
