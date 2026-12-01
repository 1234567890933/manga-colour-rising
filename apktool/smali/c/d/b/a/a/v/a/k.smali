.class public final Lc/d/b/a/a/v/a/k;
.super Landroid/widget/RelativeLayout;
.source ""


# instance fields
.field public final b:Lc/d/b/a/a/v/b/l;

.field public c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    new-instance v0, Lc/d/b/a/a/v/b/l;

    .line 1
    invoke-direct {v0, p1}, Lc/d/b/a/a/v/b/l;-><init>(Landroid/content/Context;)V

    iput-object p2, v0, Lc/d/b/a/a/v/b/l;->b:Ljava/lang/String;

    .line 2
    iput-object v0, p0, Lc/d/b/a/a/v/a/k;->b:Lc/d/b/a/a/v/b/l;

    .line 3
    iput-object p3, v0, Lc/d/b/a/a/v/b/l;->d:Ljava/lang/String;

    .line 4
    iput-object p4, v0, Lc/d/b/a/a/v/b/l;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/a/v/a/k;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/k;->b:Lc/d/b/a/a/v/b/l;

    invoke-virtual {v0, p1}, Lc/d/b/a/a/v/b/l;->a(Landroid/view/MotionEvent;)V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
