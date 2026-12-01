.class public final synthetic Lc/d/d/g/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/j/a;


# static fields
.field public static final a:Lc/d/d/g/j;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/d/g/j;

    invoke-direct {v0}, Lc/d/d/g/j;-><init>()V

    sput-object v0, Lc/d/d/g/j;->a:Lc/d/d/g/j;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method
