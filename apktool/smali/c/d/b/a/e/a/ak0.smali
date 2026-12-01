.class public final synthetic Lc/d/b/a/e/a/ak0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final b:Lc/d/b/a/e/a/gk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ak0;->b:Lc/d/b/a/e/a/gk0;

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/ak0;->b:Lc/d/b/a/e/a/gk0;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/gk0;->i:Lc/d/b/a/a/v/d;

    const/4 p2, 0x1

    .line 2
    iput-boolean p2, p1, Lc/d/b/a/a/v/d;->b:Z

    const/4 p1, 0x0

    return p1
.end method
