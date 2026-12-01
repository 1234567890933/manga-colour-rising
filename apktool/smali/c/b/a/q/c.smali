.class public final Lc/b/a/q/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/m;


# static fields
.field public static final b:Lc/b/a/q/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/q/c;

    invoke-direct {v0}, Lc/b/a/q/c;-><init>()V

    sput-object v0, Lc/b/a/q/c;->b:Lc/b/a/q/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Ljava/security/MessageDigest;)V
    .locals 0

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "EmptySignature"

    return-object v0
.end method
