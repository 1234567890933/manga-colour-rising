.class public final Lc/d/b/a/e/a/mr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/yj;

.field public final synthetic c:Lc/d/b/a/e/a/pr;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pr;Lc/d/b/a/e/a/yj;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/mr;->c:Lc/d/b/a/e/a/pr;

    iput-object p2, p0, Lc/d/b/a/e/a/mr;->b:Lc/d/b/a/e/a/yj;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/mr;->c:Lc/d/b/a/e/a/pr;

    iget-object v1, p0, Lc/d/b/a/e/a/mr;->b:Lc/d/b/a/e/a/yj;

    const/16 v2, 0xa

    .line 1
    invoke-virtual {v0, p1, v1, v2}, Lc/d/b/a/e/a/pr;->c(Landroid/view/View;Lc/d/b/a/e/a/yj;I)V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method
