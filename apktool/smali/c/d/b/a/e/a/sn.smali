.class public final Lc/d/b/a/e/a/sn;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lc/d/b/a/e/a/yn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yn;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/sn;->d:Lc/d/b/a/e/a/yn;

    iput-object p2, p0, Lc/d/b/a/e/a/sn;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/sn;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/sn;->d:Lc/d/b/a/e/a/yn;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yn;->q:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/sn;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/sn;->c:Ljava/lang/String;

    check-cast v0, Lc/d/b/a/e/a/io;

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/io;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
