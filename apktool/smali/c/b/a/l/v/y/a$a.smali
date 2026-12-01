.class public Lc/b/a/l/v/y/a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/v/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/l/v/y/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/l/v/o<",
        "Lc/b/a/l/v/g;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/l/v/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/l/v/m<",
            "Lc/b/a/l/v/g;",
            "Lc/b/a/l/v/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/b/a/l/v/m;

    const-wide/16 v1, 0x1f4

    invoke-direct {v0, v1, v2}, Lc/b/a/l/v/m;-><init>(J)V

    iput-object v0, p0, Lc/b/a/l/v/y/a$a;->a:Lc/b/a/l/v/m;

    return-void
.end method


# virtual methods
.method public b(Lc/b/a/l/v/r;)Lc/b/a/l/v/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/l/v/r;",
            ")",
            "Lc/b/a/l/v/n<",
            "Lc/b/a/l/v/g;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    new-instance p1, Lc/b/a/l/v/y/a;

    iget-object v0, p0, Lc/b/a/l/v/y/a$a;->a:Lc/b/a/l/v/m;

    invoke-direct {p1, v0}, Lc/b/a/l/v/y/a;-><init>(Lc/b/a/l/v/m;)V

    return-object p1
.end method
