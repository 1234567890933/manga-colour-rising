.class public final Ld/a/a/d;
.super Ld/a/a/f;
.source ""

# interfaces
.implements Ld/a/a/e;


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;)V
    .locals 2

    .line 1
    new-instance v0, Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;-><init>(Ljava/nio/ByteBuffer;Ld/a/a/f$a;)V

    .line 2
    invoke-direct {p0, v0}, Ld/a/a/f;-><init>(Lorg/tensorflow/lite/NativeInterpreterWrapper;)V

    .line 3
    invoke-virtual {p0}, Ld/a/a/f;->a()V

    iget-object p1, p0, Ld/a/a/f;->b:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 4
    iget-wide v0, p1, Lorg/tensorflow/lite/NativeInterpreterWrapper;->c:J

    invoke-static {v0, v1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->getSignatureKeys(J)[Ljava/lang/String;

    return-void
.end method
