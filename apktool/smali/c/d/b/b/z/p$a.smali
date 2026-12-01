.class public Lc/d/b/b/z/p$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/b/b/z/p;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/d/b/b/z/p;


# direct methods
.method public constructor <init>(Lc/d/b/b/z/p;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/z/p$a;->b:Lc/d/b/b/z/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 3

    iget v0, p1, Landroid/os/Message;->what:I

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lc/d/b/b/z/p$a;->b:Lc/d/b/b/z/p;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lc/d/b/b/z/p$c;

    .line 1
    iget-object v1, v0, Lc/d/b/b/z/p;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lc/d/b/b/z/p;->c:Lc/d/b/b/z/p$c;

    if-eq v2, p1, :cond_1

    iget-object v2, v0, Lc/d/b/b/z/p;->d:Lc/d/b/b/z/p$c;

    if-ne v2, p1, :cond_2

    :cond_1
    const/4 v2, 0x2

    invoke-virtual {v0, p1, v2}, Lc/d/b/b/z/p;->a(Lc/d/b/b/z/p$c;I)Z

    :cond_2
    monitor-exit v1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
