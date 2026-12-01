.class public final Lc/d/b/a/a/v/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic b:Lc/d/b/a/a/v/t;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/t;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/a/v/p;->b:Lc/d/b/a/a/v/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    iget-object p1, p0, Lc/d/b/a/a/v/p;->b:Lc/d/b/a/a/v/t;

    .line 1
    iget-object p1, p1, Lc/d/b/a/a/v/t;->i:Lc/d/b/a/e/a/ga2;

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/ga2;->b:Lc/d/b/a/e/a/b82;

    invoke-interface {p1, p2}, Lc/d/b/a/e/a/b82;->g(Landroid/view/MotionEvent;)V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
