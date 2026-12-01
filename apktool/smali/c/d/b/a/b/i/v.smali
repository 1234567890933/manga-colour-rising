.class public final Lc/d/b/a/b/i/v;
.super Lc/d/b/a/b/i/m;
.source ""


# instance fields
.field public b:Lc/d/b/a/b/i/b;

.field public final c:I


# direct methods
.method public constructor <init>(Lc/d/b/a/b/i/b;I)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/m;-><init>()V

    iput-object p1, p0, Lc/d/b/a/b/i/v;->b:Lc/d/b/a/b/i/b;

    iput p2, p0, Lc/d/b/a/b/i/v;->c:I

    return-void
.end method


# virtual methods
.method public final h0(ILandroid/os/IBinder;Landroid/os/Bundle;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/b/i/v;->b:Lc/d/b/a/b/i/b;

    const-string v1, "onPostInitComplete can be called only once per call to getRemoteService"

    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/b/i/v;->b:Lc/d/b/a/b/i/b;

    iget v1, p0, Lc/d/b/a/b/i/v;->c:I

    .line 1
    iget-object v2, v0, Lc/d/b/a/b/i/b;->e:Landroid/os/Handler;

    new-instance v3, Lc/d/b/a/b/i/x;

    invoke-direct {v3, v0, p1, p2, p3}, Lc/d/b/a/b/i/x;-><init>(Lc/d/b/a/b/i/b;ILandroid/os/IBinder;Landroid/os/Bundle;)V

    const/4 p1, 0x1

    const/4 p2, -0x1

    invoke-virtual {v2, p1, v1, p2, v3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lc/d/b/a/b/i/v;->b:Lc/d/b/a/b/i/b;

    return-void
.end method
