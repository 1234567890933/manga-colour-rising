.class public Lc/d/d/f/a/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/f/a/a;


# static fields
.field public static volatile b:Lc/d/d/f/a/a;


# instance fields
.field public final a:Lc/d/b/a/f/a/a;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/a/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lc/d/d/f/a/b;->a:Lc/d/b/a/f/a/a;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    return-void
.end method
