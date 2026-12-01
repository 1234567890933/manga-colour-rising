.class public Ld/a/a/i/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld/a/a/b;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld/a/a/i/a$a;,
        Ld/a/a/i/a$b;
    }
.end annotation


# instance fields
.field public b:Ld/a/a/i/a$a;

.field public c:Ld/a/a/i/a$b;

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Ld/a/a/i/a$a;

    invoke-direct {v0}, Ld/a/a/i/a$a;-><init>()V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lorg/tensorflow/lite/TensorFlowLite;->a()V

    iput-object v0, p0, Ld/a/a/i/a;->b:Ld/a/a/i/a$a;

    return-void
.end method


# virtual methods
.method public b()J
    .locals 2

    .line 1
    iget-object v0, p0, Ld/a/a/i/a;->c:Ld/a/a/i/a$b;

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/IllegalStateException;

    iget-boolean v1, p0, Ld/a/a/i/a;->d:Z

    if-eqz v1, :cond_0

    const-string v1, "Should not access delegate after delegate has been closed."

    goto :goto_0

    :cond_0
    const-string v1, "Should not access delegate before interpreter has been constructed."

    :goto_0
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 2
    :cond_1
    check-cast v0, Lorg/tensorflow/lite/nnapi/NnApiDelegateImpl;

    .line 3
    iget-wide v0, v0, Lorg/tensorflow/lite/nnapi/NnApiDelegateImpl;->b:J

    return-wide v0
.end method

.method public close()V
    .locals 1

    iget-object v0, p0, Ld/a/a/i/a;->c:Ld/a/a/i/a$b;

    if-eqz v0, :cond_0

    check-cast v0, Lorg/tensorflow/lite/nnapi/NnApiDelegateImpl;

    invoke-virtual {v0}, Lorg/tensorflow/lite/nnapi/NnApiDelegateImpl;->close()V

    const/4 v0, 0x0

    iput-object v0, p0, Ld/a/a/i/a;->c:Ld/a/a/i/a$b;

    :cond_0
    return-void
.end method
