.class public final Lc/d/b/a/e/a/x92;
.super Lb/d/a/d;
.source ""


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lc/d/b/a/e/a/q3;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/q3;[B)V
    .locals 0

    invoke-direct {p0}, Lb/d/a/d;-><init>()V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lc/d/b/a/e/a/x92;->a:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/x92;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/q3;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    .line 1
    iput-object v0, p1, Lc/d/b/a/e/a/q3;->b:Lb/d/a/b;

    iput-object v0, p1, Lc/d/b/a/e/a/q3;->a:Lb/d/a/e;

    :cond_0
    return-void
.end method
