package coach.hochsauerland.kata;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class TreeNode<T> {

    private final TreeNode<T> parent;
    private T content;

    private List<TreeNode<T>> children = new ArrayList<>();

    public TreeNode(final T content) {
        this.content = content;
        this.parent = null;
    }

    public TreeNode(final T content, final TreeNode<T> parent) {
        this.parent = parent;
        this.content = content;
    }

    public void addChild(final TreeNode<T> child) {
        this.children.add(child);
    }

    public void removeChild(final TreeNode<T> child) {
        this.children.remove(child);
    }

    public Stream<TreeNode<T>> children() {
        return children.stream();
    }


    public T getContent() {
        return content;
    }

    public TreeNode<T> getParent() {
        return parent;
    }

    public void setContent(final T content) {
        this.content = content;
    }
}
