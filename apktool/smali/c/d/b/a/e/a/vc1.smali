.class public final Lc/d/b/a/e/a/vc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/mi1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/mi1;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/od1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/od1<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/qd1;

.field public final c:Lc/d/b/a/e/a/ds2;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lc/d/b/a/e/a/os2;

.field public final g:Lc/d/b/a/e/a/ai1;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/od1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/os2;Lc/d/b/a/e/a/ai1;)V
    .locals 0
    .param p7    # Lc/d/b/a/e/a/ai1;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/od1<",
            "TR;>;",
            "Lc/d/b/a/e/a/qd1;",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/os2;",
            "Lc/d/b/a/e/a/ai1;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vc1;->a:Lc/d/b/a/e/a/od1;

    iput-object p2, p0, Lc/d/b/a/e/a/vc1;->b:Lc/d/b/a/e/a/qd1;

    iput-object p3, p0, Lc/d/b/a/e/a/vc1;->c:Lc/d/b/a/e/a/ds2;

    iput-object p4, p0, Lc/d/b/a/e/a/vc1;->d:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/e/a/vc1;->e:Ljava/util/concurrent/Executor;

    iput-object p6, p0, Lc/d/b/a/e/a/vc1;->f:Lc/d/b/a/e/a/os2;

    iput-object p7, p0, Lc/d/b/a/e/a/vc1;->g:Lc/d/b/a/e/a/ai1;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/ai1;
    .locals 1
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/vc1;->g:Lc/d/b/a/e/a/ai1;

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/mi1;
    .locals 9

    new-instance v8, Lc/d/b/a/e/a/vc1;

    iget-object v1, p0, Lc/d/b/a/e/a/vc1;->a:Lc/d/b/a/e/a/od1;

    iget-object v2, p0, Lc/d/b/a/e/a/vc1;->b:Lc/d/b/a/e/a/qd1;

    iget-object v3, p0, Lc/d/b/a/e/a/vc1;->c:Lc/d/b/a/e/a/ds2;

    iget-object v4, p0, Lc/d/b/a/e/a/vc1;->d:Ljava/lang/String;

    iget-object v5, p0, Lc/d/b/a/e/a/vc1;->e:Ljava/util/concurrent/Executor;

    iget-object v6, p0, Lc/d/b/a/e/a/vc1;->f:Lc/d/b/a/e/a/os2;

    iget-object v7, p0, Lc/d/b/a/e/a/vc1;->g:Lc/d/b/a/e/a/ai1;

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Lc/d/b/a/e/a/vc1;-><init>(Lc/d/b/a/e/a/od1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/os2;Lc/d/b/a/e/a/ai1;)V

    return-object v8
.end method

.method public final zza()Ljava/util/concurrent/Executor;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/vc1;->e:Ljava/util/concurrent/Executor;

    return-object v0
.end method
