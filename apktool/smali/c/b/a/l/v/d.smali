.class public Lc/b/a/l/v/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/l/v/d$a;,
        Lc/b/a/l/v/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/l/v/n<",
        "Ljava/io/File;",
        "Ljava/nio/ByteBuffer;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/l/o;)Lc/b/a/l/v/n$a;
    .locals 0

    check-cast p1, Ljava/io/File;

    .line 1
    new-instance p2, Lc/b/a/l/v/n$a;

    new-instance p3, Lc/b/a/q/d;

    invoke-direct {p3, p1}, Lc/b/a/q/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/l/v/d$a;

    invoke-direct {p4, p1}, Lc/b/a/l/v/d$a;-><init>(Ljava/io/File;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/l/v/n$a;-><init>(Lc/b/a/l/m;Lc/b/a/l/t/d;)V

    return-object p2
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/io/File;

    const/4 p1, 0x1

    return p1
.end method
