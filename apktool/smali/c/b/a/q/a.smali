.class public final Lc/b/a/q/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/m;


# static fields
.field public static final synthetic d:I


# instance fields
.field public final b:I

.field public final c:Lc/b/a/l/m;


# direct methods
.method public constructor <init>(ILc/b/a/l/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lc/b/a/q/a;->b:I

    iput-object p2, p0, Lc/b/a/q/a;->c:Lc/b/a/l/m;

    return-void
.end method


# virtual methods
.method public b(Ljava/security/MessageDigest;)V
    .locals 2

    iget-object v0, p0, Lc/b/a/q/a;->c:Lc/b/a/l/m;

    invoke-interface {v0, p1}, Lc/b/a/l/m;->b(Ljava/security/MessageDigest;)V

    const/4 v0, 0x4

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    iget v1, p0, Lc/b/a/q/a;->b:I

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lc/b/a/q/a;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lc/b/a/q/a;

    iget v0, p0, Lc/b/a/q/a;->b:I

    iget v2, p1, Lc/b/a/q/a;->b:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lc/b/a/q/a;->c:Lc/b/a/l/m;

    iget-object p1, p1, Lc/b/a/q/a;->c:Lc/b/a/l/m;

    invoke-interface {v0, p1}, Lc/b/a/l/m;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lc/b/a/q/a;->c:Lc/b/a/l/m;

    iget v1, p0, Lc/b/a/q/a;->b:I

    invoke-static {v0, v1}, Lc/b/a/r/j;->f(Ljava/lang/Object;I)I

    move-result v0

    return v0
.end method
