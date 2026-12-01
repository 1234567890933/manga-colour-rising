.class public Lc/d/b/b/o/i;
.super Lb/i/j/a;
.source ""


# instance fields
.field public final synthetic d:Lc/d/b/b/o/g;


# direct methods
.method public constructor <init>(Lc/d/b/b/o/g;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/o/i;->d:Lc/d/b/b/o/g;

    invoke-direct {p0}, Lb/i/j/a;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;Lb/i/j/b0/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb/i/j/a;->a:Landroid/view/View$AccessibilityDelegate;

    .line 2
    iget-object v1, p2, Lb/i/j/b0/b;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 3
    invoke-virtual {v0, p1, v1}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 4
    iget-object p1, p0, Lc/d/b/b/o/i;->d:Lc/d/b/b/o/g;

    .line 5
    iget-object p1, p1, Lc/d/b/b/o/g;->e0:Landroid/view/View;

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/d/b/b/o/i;->d:Lc/d/b/b/o/g;

    const v0, 0x7f120099

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lc/d/b/b/o/i;->d:Lc/d/b/b/o/g;

    const v0, 0x7f120097

    :goto_0
    invoke-virtual {p1, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lb/i/j/b0/b;->k(Ljava/lang/CharSequence;)V

    return-void
.end method
